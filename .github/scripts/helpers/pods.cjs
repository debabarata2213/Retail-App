const { getFileChanges } = require('./changes.cjs');

let podfileDiffLines = [];
let podfileChecked = false;
const getPodfileDiffLines = async (context, octokit, pull_request_number) => {
    if (!podfileChecked) {
        podfileDiffLines = await getFileChanges(context, octokit, pull_request_number, "gradle/backbase.versions.toml");
        podfileChecked = true;
    }
    return podfileDiffLines;
}

const getTestTargetsFromPods = async (testTarget, pods, context, octokit, pull_request_number) => {
    const podfileDiffLines = await getPodfileDiffLines(context, octokit, pull_request_number);
    let testTargetList = [];
    if (podfileDiffLines.length !== 0) {
        for (const podRegex of pods) {
            const regex = new RegExp(podRegex);
            for (const line of podfileDiffLines) {
                if (regex.test(line)) {
                    if (testTargetList.indexOf(testTarget) === -1) {
                        console.log(`✅ Dependency version Match found for ${testTarget}: ${line} matches ${podRegex}`);
                        testTargetList.push(testTarget);
                    }
                }
            }
        }
    }
    return testTargetList;
}

const podsContainNonStablePods = async (context, octokit, pull_request_number) => {
    const podfileDiffLines = await getPodfileDiffLines(context, octokit, pull_request_number);
    const regex = /^.*\d\.\d\.\d-[a-zA-Z]+.*$/;
    for (const line of podfileDiffLines) {
        if (regex.test(line)) {
            return true;
        }
    }
    return false
}

module.exports = {
    getTestTargetsFromPods,
    podsContainNonStablePods,
    getPodfileDiffLines
}