const { getCommits } = require('./commits.cjs');

const getPreviousPRChecks = async (context, octokit, pull_request_number, commit) => {
    try {
        let headSha = commit.sha;

        // Fetch all check runs for this PR's head commit
        let page = 1;
        let hasMore = true;
        const checksResponse = [];

        while (hasMore) {
            const { data } = await octokit.rest.checks.listForRef({
                owner: context.repo.owner,
                repo: context.repo.repo,
                ref: headSha,
                per_page: 100,
                page: page,
            });
            checksResponse.push(...data.check_runs);
            hasMore = data.check_runs.length === 100;
            page++;
        }
        // Categorize the checks by their conclusion
        const checkResults = {
            success: [],
            other: []
        };

        checksResponse.filter((check) => check.name.match(/^.* \(.*,.*,.*,.*\)$/)).forEach(check => {
            const regex = /\(([^)]+)\)/;
            const inner = check.name.match(regex)?.[1];
            const values = inner.match(/\w+/g);

            const [test_target, app, app_scheme, uitest_scheme] = values;
            if (check.status === 'completed' && check.conclusion === 'success') {
                checkResults.success.push({
                    name: check.name,
                    url: check.html_url,
                    started_at: check.started_at,
                    completed_at: check.completed_at,
                    target_url: check.details_url + `?pr=${pull_request_number}`,
                    test_target,
                    app,
                    app_scheme,
                    uitest_scheme,
                });
            } else {
                checkResults.other.push({
                    name: check.name,
                    url: check.html_url,
                    conclusion: check.conclusion,
                    started_at: check.started_at,
                    completed_at: check.completed_at,
                    target_url: check.details_url + `?pr=${pull_request_number}`,
                    test_target,
                    app,
                    app_scheme,
                    uitest_scheme,
                });
            }
        });
        return checkResults;
    } catch (error) {
        console.error(`Error fetching PR checks: ${error.message}`);
        return null;
    }
};

const getPreviousSuccessfulChecks = async (context, octokit, pull_request_number, testTargetsInLastCommit) => {
    let commits = await getCommits(context, octokit, pull_request_number);
    commits.pop();
    let previousSuccessfulChecks = [];
    for (const commit of commits) {
        const previousChecks = await getPreviousPRChecks(context, octokit, pull_request_number, commit);
        previousChecks.success.forEach((check) => {
            if (!previousSuccessfulChecks.some((previousCheck) => previousCheck.name === check.name)
                && !testTargetsInLastCommit.some((lastCommitTest) => lastCommitTest.test_target === check.test_target && lastCommitTest.app === check.app && lastCommitTest.app_scheme === check.app_scheme && lastCommitTest.uitest_scheme === check.uitest_scheme)) {
                previousSuccessfulChecks.push(check);
            }
        })
        previousChecks.other.forEach((check) => {
            if (previousSuccessfulChecks.some((previousCheck) => previousCheck.name === check.name)) {
                previousSuccessfulChecks = previousSuccessfulChecks.filter((previousCheck) => previousCheck.name !== check.name);
            }
        })
    }
    return previousSuccessfulChecks;
}

const reSendSuccessfulChecks = async (context, octokit, pull_request_number, previousSuccessfulChecks) => {

    const { data: pullRequest } = await octokit.rest.pulls.get({
        owner: context.repo.owner,
        repo: context.repo.repo,
        pull_number: pull_request_number,
    });

    const headSha = pullRequest.head.sha;

    for (const check of previousSuccessfulChecks) {
        console.log(`\n🔄 Re-sending successful check: ${check.name}`);
        await octokit.rest.repos.createCommitStatus({
            owner: context.repo.owner,
            repo: context.repo.repo,
            sha: headSha,
            state: 'success',
            context: check.name,
            description: 'No relevant changes since last commit.',
            target_url: check.target_url
        })
    }
}

module.exports = {
    getPreviousPRChecks,
    getPreviousSuccessfulChecks,
    reSendSuccessfulChecks
}