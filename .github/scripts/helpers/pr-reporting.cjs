const title = `# 🔍 Dynamic Test Report\n`
const updatePRComment = async (context, octokit, pull_request_number, content) => {
  try {
    // Find existing comments by this bot
    let page = 1;
    let hasMore = true;
    const comments = [];
    while (hasMore) {
      const { data } = await octokit.rest.issues.listComments({
        owner: context.repo.owner,
        repo: context.repo.repo,
        issue_number: pull_request_number,
        per_page: 100,
        page: page,
      });
      comments.push(...data);
      hasMore = data.length === 100;
      page++;
    }

    // Look for our specific comment (we'll use a static identifier for the PR)
    const existingComment = comments.find(comment =>
      comment.body.includes(title)
    );
    const commentBody = `${content}`;
    if (existingComment) {
      // Update existing comment
      await octokit.rest.issues.updateComment({
        owner: context.repo.owner,
        repo: context.repo.repo,
        comment_id: existingComment.id,
        body: commentBody,
      });
    } else {
      // Create new comment
      await octokit.rest.issues.createComment({
        owner: context.repo.owner,
        repo: context.repo.repo,
        issue_number: pull_request_number,
        body: commentBody,
      });
    }
  } catch (error) {
    console.error(`Error updating PR comment: ${error.message}`);
  }
}

// Function to generate a report of the script results
const generateReport = (testTargets, errorMessage = null) => {
  let report = title;

  if (errorMessage !== null) {
    report += `### ❌ ${errorMessage}`;
    return report;
  }

  // Group test targets by app and app_scheme
  const groupedTests = {};
  testTargets.forEach(target => {
    if (!groupedTests[target.app]) {
      groupedTests[target.app] = {};
    }
    if (!groupedTests[target.app][target.app_scheme]) {
      groupedTests[target.app][target.app_scheme] = [];
    }
    groupedTests[target.app][target.app_scheme].push(target);
  });

  if (testTargets.length > 0) {
    // Loop through grouped tests
    for (const app in groupedTests) {
      report += `### ${app}\n`;

      for (const scheme in groupedTests[app]) {
        const testsForScheme = groupedTests[app][scheme];

        testsForScheme.forEach(test => {
          report += `  🔘 ${test.test_target}\n`;
        });

        report += '\n';
      }
    }
  } else {
    report += `No test targets identified for this commit.\n`;
  }

  return report;
}

module.exports = {
  updatePRComment,
  generateReport
}