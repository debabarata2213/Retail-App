const core = require("@actions/core");
const github = require("@actions/github");
const { generateReport, updatePRComment } = require('./helpers/pr-reporting.cjs');
const { getChangedFiles, getLastCommitChanges } = require('./helpers/changes.cjs');
const { reSendSuccessfulChecks, getPreviousSuccessfulChecks } = require('./helpers/previous-prs.cjs');
const { getTestTargets, getTargetsForBuilding } = require('./helpers/targets.cjs');
const { podsContainNonStablePods } = require('./helpers/pods.cjs');

const token = process.env.GITHUB_TOKEN
const octokit = github.getOctokit(token);
const { context } = github;
const pull_request_number = context.payload.pull_request.number;
const maximumTestTargets = 250;

// function to remove duplicates based on test_target and app
function removeDuplicateTestTargets(testTargets) {
  const seen = new Set();
  return testTargets.filter(({ test_target, app }) => {
    const key = `${test_target}-${app}`;
    if (seen.has(key)) return false;
    seen.add(key);
    return true;
  });
}

(async () => {
  try {
    const changedFilesInPR = await getChangedFiles(context, octokit, pull_request_number);
    const changedFilesInLastCommit = await getLastCommitChanges(context, octokit, pull_request_number);
    const changedFilesInLastCommitFiltered = changedFilesInLastCommit.filter((file) => changedFilesInPR.some((changedFile) => changedFile.filename === file.filename));
    const testTargetsInLastCommit = await getTestTargets(context, octokit, pull_request_number, changedFilesInLastCommitFiltered);
    const testTargetsInPR = await getTestTargets(context, octokit, pull_request_number, changedFilesInPR);
    const previousSuccessfulChecks = await getPreviousSuccessfulChecks(context, octokit, pull_request_number, testTargetsInLastCommit);

    const testTargetsThatFailedInPreviousCommit = testTargetsInPR.filter((targetTest) => {
      return !previousSuccessfulChecks.some((previousCheck) => previousCheck.test_target === targetTest.test_target && previousCheck.app === targetTest.app && previousCheck.app_scheme === targetTest.app_scheme && previousCheck.uitest_scheme === targetTest.uitest_scheme);
    });

    const finalTestTargets = testTargetsInLastCommit;
    testTargetsThatFailedInPreviousCommit.forEach((testTarget) => {
      if (!testTargetsInLastCommit.some((lastCommitTest) => lastCommitTest.test_target === testTarget.test_target && lastCommitTest.app === testTarget.app && lastCommitTest.app_scheme === testTarget.app_scheme && lastCommitTest.uitest_scheme === testTarget.uitest_scheme)) {
        finalTestTargets.push(testTarget);
      }
    });

    console.log("\n\n\n🎉🎉🎉🎉🎉🎉🎉🎉🎉🎉🎉🎉🎉\n")
    console.log(finalTestTargets);
    console.log("\n🎉🎉🎉🎉🎉🎉🎉🎉🎉🎉🎉🎉🎉")
    await reSendSuccessfulChecks(context, octokit, pull_request_number, previousSuccessfulChecks);

    const buildTargets = await getTargetsForBuilding();

    // deduplicated test targets
    const deduplicatedTestTargets = removeDuplicateTestTargets(finalTestTargets);
    core.setOutput("targets", JSON.stringify(deduplicatedTestTargets.slice(0, maximumTestTargets)));

    core.setOutput("build_targets", JSON.stringify(buildTargets));

    const report = generateReport(testTargetsInPR);
    await updatePRComment(context, octokit, pull_request_number, report);

    if (await podsContainNonStablePods(context, octokit, pull_request_number)) {
      console.log("🚨 dependency contain non-stable version, skipping build");
      process.exit(1);
    }
  } catch (error) {
    console.log("🔴🔴🔴🔴🔴🔴🔴🔴🔴🔴🔴🔴🔴")
    console.log(error)
    console.log("🔴🔴🔴🔴🔴🔴🔴🔴🔴🔴🔴🔴🔴")
    core.setFailed(`${error.message}`);
    const errorReport = generateReport([], error.message);
    await updatePRComment(context, octokit, pull_request_number, errorReport);
    process.exit(1);
  }
})();
