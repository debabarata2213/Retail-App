const getCommits = async (context, octokit, pull_request_number) => {
    let page = 1;
    let hasMore = true;
    const commits = [];

    while (hasMore) {
        const { data } = await octokit.rest.pulls.listCommits({
            owner: context.repo.owner,
            repo: context.repo.repo,
            pull_number: pull_request_number,
            per_page: 100,
            page: page,
        });

        commits.push(...data);
        hasMore = data.length === 100;
        page++;
    }

    // If there are no commits, return empty array
    if (commits.length === 0) {
        console.log(`\n⚠️ No commits found in PR #${pull_request_number}\n`);
        return [];
    }

    return commits;
}

const getLastCommit = async (context, octokit, pull_request_number) => {
    const commits = await getCommits(context, octokit, pull_request_number);
    const lastCommit = commits[commits.length - 1];
    return lastCommit;
}

module.exports = {
    getCommits,
    getLastCommit
}