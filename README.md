# android-banking-apps
Repository with the android banking app

## Installation

### Prerequisites

[Android Studio](https://developer.android.com/studio)

[Backbase JFrog repository](https://repo.backbase.com/ui/login/)

### Setting up `gradle.properties`

To configure your Gradle properties, follow these steps:

*  **Navigate to the `.gradle` Directory**  
   Open your terminal and navigate to the Gradle configuration directory:
   ```bash
   cd ~/.gradle/
   ```
   > **Note**: The `~` symbol represents your home directory.

* **Create `gradle.properties` File**  
  If `gradle.properties` does not already exist, create it by running:
   ```bash
   touch gradle.properties
   ```

* **Retrieve Your Encrypted Password**
    - Log in to **Repo**.
    - Click on your name in the top right corner and select Edit profile.
    - Copy API Key or click on Generate an Identity token
    - Copy the API KEY.

* **Add Configuration to `gradle.properties`**  
  Open `gradle.properties` and add the following lines, replacing `your_api_key` with the copied password:
   ```properties
    repoRepoUrl=https://repo.backbase.com/android
    repoRetailRepoUrl=https://repo.backbase.com/android-retail
    repoBusinessRepoUrl=https://repo.backbase.com/android-business
    repoDesignRepoUrl=https://repo.backbase.com/design-android
    repoIdentityRepoUrl=https://repo.backbase.com/android-identity
    repoFlowRepoUrl=https://repo.backbase.com/android-flow-production
    repoEngagementChannelsRepoUrl=http://repo.backbase.com/android-engagement-channels
    repoMobileNotificationsRepoUrl=http://repo.backbase.com/android-mobile-notifications

    backbaseRepoUsername=<your repo username>
    backbaseRepoPassword=<your repo api key>
   ```

* **Save and Close**  
   After adding the details, save and close the file.

> **Note**: You may need to restart Android Studio for it to recognize the new gradle.properties file.

## Run

### Identity SDK

This project takes the dependency of [Identity SDK](https://community.backbase.com/documentation/identity/latest/isdk_reference) for managing authentication of all users. The SDK warrants that we add [FacetID](https://community.backbase.com/documentation/mobile-sdk/3-6-11/FIDO_support?bb=1#facet_ids) to the configured environment. Facet ID is a unique key mapped with your debug.keystore. Kindly go through this [confluence page](https://community.backbase.com/documentation/identity_mobile_sdk/latest/facet_ids) and retrieve your machine's Facet ID, then pass it to either the team managing the environment.

### Switching Between Apps

This repository supports two distinct applications: **Business Banking** and **Retail Banking**. You can easily switch between these apps using Android Studio's run configurations:

* Open the **Run Configuration** dropdown in Android Studio.
* Select either **Business** or **Retail** from the list.
* Click **Run** ▶️ to launch the selected app independently.

## Testing

Android banking apps emphasizes comprehensive testing to ensure code quality and reliability. We utilize a variety of testing methodologies, including:

**Unit Tests:**

Located in the `src/test/java` directory, these tests focus on individual components in isolation. We use JUnit and Mockito to write and execute unit tests.

**UI Tests:**

We employ UI tests to verify the correctness of the user interface and user interactions. These tests are also located in the `src/androidTest/java` directory and use Espresso to simulate user actions and validate UI elements.

**Running Tests:**

You can run tests directly from Android Studio by right-clicking on a test class or method and selecting "Run". Alternatively, you can execute tests from the command line using Gradle:
*  Run all unit tests `./gradlew test`
*  Run all instrumented tests `./gradlew connectedAndroidTest`

NOTE: For a local run of the Identity tests related to the OTP flows (the packages authentication.reset_a_forgotten_passcode and authentication.reset_a_forgotten_password), you need to replace `MailosaurClient(apiKey)` inside `MailosaurHelper.kt` with a hardcoded API key string. Please reach out to the Identity team for the API key. The tests fetch the API key from a GitHub secret during a CI run and they will not work locally otherwise.
