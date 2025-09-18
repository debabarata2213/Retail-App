const { getLastCommit } = require('./commits.cjs');

const listFiles = async (context, octokit, pull_request_number) => {
    let page = 1;
    let hasMore = true;
    const files = [];

    while (hasMore) {
        const { data } = await octokit.rest.pulls.listFiles({
            owner: context.repo.owner,
            repo: context.repo.repo,
            pull_number: pull_request_number,
            per_page: 100,
            page: page,
        });

        files.push(...data);
        hasMore = data.length === 100;
        page++;
    }

    return files;
}

const getChangedFiles = async (context, octokit, pull_request_number) => {
    const files = await listFiles(context, octokit, pull_request_number);
    return files.map((file) => ({
        filename: file.filename,
        status: file.status,
    }));
};

const getLastCommitChanges = async (context, octokit, pull_request_number) => {
    try {
        const lastCommit = await getLastCommit(context, octokit, pull_request_number);
        let baseTree = lastCommit.parents.length > 0 ? lastCommit.parents[0].sha : '';

        let page = 1;
        let hasMore = true;
        const files = [];

        while (hasMore) {
            const { data: comparison } = await octokit.rest.repos.compareCommits({
                owner: context.repo.owner,
                repo: context.repo.repo,
                base: baseTree,
                head: lastCommit.sha,
                per_page: 100,
                page: page,
            });

            files.push(...comparison.files);
            hasMore = comparison.files.length === 100;
            page++;
        }

        console.log(`\n🔍 Found ${files.length} files changed in the last commit (${lastCommit.sha.substring(0, 7)})\n`);

        return files.map((file) => ({
            filename: file.filename,
            status: file.status,
        }));
    } catch (error) {
        console.error(`Error fetching last commit changes: ${error.message}`);
        return [];
    }
};

const getFileChanges = async (context, octokit, pull_request_number, filename) => {

    const files = await listFiles(context, octokit, pull_request_number);

    // Find the file's diff (patch)
    const file = files.find((f) => f.filename === filename);
    if (!file) {
        console.log(`\n👍 File ${filename} was not changed in this PR.\n`);
        return [];
    }

    let patch = file.patch;

    // If patch is undefined (too large), fetch it using compare API
    if (!patch) {
        console.log(`\n⚠️ File ${filename} is too large.\n`);
        try {
            const { data: pr } = await octokit.rest.pulls.get({
                owner: context.repo.owner,
                repo: context.repo.repo,
                pull_number: pull_request_number,
            });

            const { data: comparison } = await octokit.rest.repos.compareCommits({
                owner: context.repo.owner,
                repo: context.repo.repo,
                base: pr.base.sha,
                head: pr.head.sha,
            });

            const fileData = comparison.files.find(f => f.filename === filename);
            if (fileData) {
                patch = fileData.patch;
            }
        } catch (error) {
            console.error(`Error fetching patch data: ${error.message}`);
            return [];
        }
    }

    if (!patch) {
        console.log(`\n⚠️ Could not retrieve patch data for ${filename}\n`);
        return [];
    }

    // Extract meaningful diff lines (similar to: grep '^[+-]' | grep -Ev '^(---|\+\+\+)')
    const diffLines = patch
        .split("\n")
        .filter((line) => line.startsWith("+") || line.startsWith("-")) // Only added/removed lines
        .filter((line) => !line.startsWith("---") && !line.startsWith("+++")) // Remove metadata
        .map((line) => line.substring(1)); // Remove leading `+` or `-`

    console.log(`\n📄 Extracted ${diffLines.length} relevant changes from ${filename}\n`);
    return diffLines;
}

module.exports = {
    getChangedFiles,
    getLastCommitChanges,
    getFileChanges
}