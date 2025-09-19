const fs = require('fs');
const path = require('path');
const yaml = require('js-yaml');
const core = require('@actions/core');
const { getTestTargetsFromPods } = require('./pods.cjs');

const readYamlFile = (filePath) => {
    try {
        return yaml.load(fs.readFileSync(filePath, "utf8"));
    } catch (error) {
        core.setFailed(`Error reading YAML file: ${filePath} - ${error.message}`);
        throw new Error(`Error reading YAML file: ${filePath} - ${error.message}`);
    }
};

const getAllTestFiles = (dir) => {
    let testFiles = [];
    const files = fs.readdirSync(dir);
    const testRegex = new RegExp(".*Test(s)?\.swift$");
    for (const file of files) {
        const filePath = path.join(dir, file);
        if (fs.statSync(filePath).isDirectory()) {
            testFiles = testFiles.concat(getAllTestFiles(filePath));
        } else {
            if (testRegex.test(file)) {
                testFiles.push(filePath);
            }
        }
    }
    return testFiles;
};

const isTest = (file) => {
    const testName = path.basename(file, path.extname(file));
    const testRegex = new RegExp(".*Test(s)?$");
    const isTestFile = testRegex.test(testName);
    const testClassRegex = /^.*class\s+.*Test(s)?.*$/m;

    if (isTestFile) {
        if (fs.existsSync(file)) {
            const testFileContent = fs.readFileSync(file, "utf8");
            const lines = testFileContent.split('\n');
            const isTestClass = lines.some(line => testClassRegex.test(line));
            return isTestClass;
        }
    }

    return false;
}

const getTestName = (file) => {
    const testName = path.basename(file, path.extname(file));
    const testRegex = new RegExp(".*Test(s)?$");
    const isTestFile = testRegex.test(testName);

    if (isTestFile) {
        if (fs.existsSync(file)) {
            const testFileContent = fs.readFileSync(file, "utf8");
            const regex = /\b(?:class|extension)\s+(\w+)(?=\s*[:{])/g;

            let match = regex.exec(testFileContent)
            if (match && match.length > 1) {
                return match[1]
            }
            return undefined;
        }
    }

    return undefined;
}

const getTargetsForBuilding = async () => {
    const buildTargets = [];
    const testTargetsFile = ".github/test_targets.yml";
    const testTargetsYaml = readYamlFile(testTargetsFile);

    for (const app in testTargetsYaml.apps || {}) {
        const appConfig = testTargetsYaml.apps[app];
        const { app_scheme, uitest_scheme } = appConfig;

        buildTargets.push({
            app,
            app_scheme,
            uitest_scheme,
        });
    }

    return buildTargets;
}

const getTestTargets = async (context, octokit, pull_request_number, changedFiles) => {
    // Extract only filenames for processing
    const changedFileNames = changedFiles.map((file) => file.filename);

    console.log("Changed files in PR:", changedFileNames);

    const extensionsToConsider = ['swift', 'json', 'plist', 'strings', 'xcconfig', 'xctestplan', 'storyboard', 'xcassets', 'der', 'entitlements']
    const projectFilesChanged = changedFileNames.some(fileName => extensionsToConsider.some(extension => fileName.endsWith(`.${extension}`)));

    // Read test_targets.yml
    const testTargetsFile = ".github/test_targets.yml";
    const testTargetsYaml = readYamlFile(testTargetsFile);
    const targetTests = [];

    // Process test targets
    for (const app in testTargetsYaml.apps || {}) {
        console.log(`\n\n\n🚀 Processing ${app}...\n`)
        const appConfig = testTargetsYaml.apps[app];
        const { app_scheme, uitest_scheme, test_targets = {} } = appConfig;
        let testTargetList = [];

        for (const testTarget in test_targets) {
            const { files = [], pods = [] } = test_targets[testTarget];
            for (const file of files) {
                const fileRegex = new RegExp(file);
                for (const changedFileName of changedFileNames) {
                    if (fileRegex.test(changedFileName)) {
                        if (testTargetList.indexOf(testTarget) === -1) {
                            console.log(`✅ File Match found for ${testTarget}: ${changedFileName} matches ${file}`);
                            testTargetList.push(testTarget);
                        }
                    }
                }
            }

            const testTargetsFromPods = await getTestTargetsFromPods(testTarget, pods, context, octokit, pull_request_number);
            testTargetList = testTargetList.concat(testTargetsFromPods);
        }

        // Check added/modified/deleted test files
        for (const testDir of appConfig.tests_folders || []) {
            const addedFiles = changedFiles.filter((file) => file.status === "added" && file.filename.startsWith(`${testDir}/`));
            const deletedFiles = changedFiles.filter((file) => file.status === "removed" && file.filename.startsWith(`${testDir}/`));
            const modifiedFiles = changedFiles.filter((file) => file.status === "modified" && file.filename.startsWith(`${testDir}/`));
            for (const file of addedFiles) {
                const testName = file.filename.split("/").pop().split(".")[0];
                if (isTest(file.filename) && !testTargetsYaml.apps[app].test_targets[testName]) {
                    throw new Error(`${testName} is added but not in .github/test_targets.yml`);
                } else {
                    const testName = getTestName(file.filename);
                    if (testName && testTargetList.indexOf(testName) === -1) {
                        testTargetList.push(testName);
                    }
                }
            }

            for (const file of deletedFiles) {
                const testName = file.filename.split("/").pop().split(".")[0];
                if (isTest(file.filename) && testTargetsYaml.apps[app].test_targets[testName]) {
                    throw new Error(`${testName} is deleted but still in .github/test_targets.yml`);
                }
            }

            let testFilesContainingScreen = [];
            let screen = ""
            for (const file of modifiedFiles) {
                const testName = file.filename.split("/").pop().split(".")[0];
                const screenRegex = new RegExp(".*Screen.*");

                if (screenRegex.test(testName)) {
                    screen = testName;
                    testFilesContainingScreen = [];
                    const testFiles = getAllTestFiles(testDir);
                    for (const testFilePath of testFiles) {
                        const testFileContent = fs.readFileSync(testFilePath, "utf8");
                        if (testFileContent.includes(` ${testName}(`)) {
                            const testName = getTestName(testFilePath);
                            if (!testFilesContainingScreen.includes(testFilePath)) {
                                testFilesContainingScreen.push(testFilePath);
                            }
                            if (testTargetList.indexOf(testName) === -1) {
                                testTargetList.push(testName);
                            }
                        }
                    }
                    if (testFilesContainingScreen.length > 1) {
                        console.log(`\n✅ ${testName} has changed and it is referenced in: \n  - ${testFilesContainingScreen.join("\n  - ")}`);
                    }
                } else {
                    const testName = getTestName(file.filename);
                    if (testName && testTargetList.indexOf(testName) === -1) {
                        testTargetList.push(testName);
                    }
                }
            }
        }

        if (testTargetList.length === 0 && projectFilesChanged) {
            testTargetList = ["SanityTests"];
        }

        for (const testTarget of testTargetList) {
            targetTests.push({
                test_target: testTarget,
                app,
                app_scheme,
                uitest_scheme,
            });
        }
    }

    return targetTests;
}

module.exports = {
    getTargetsForBuilding,
    getTestTargets
}