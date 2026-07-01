# My Sukoon Mobile Automation Framework

This repository contains the mobile automation framework for the **My Sukoon** app.
It is built with **Java 17**, **Maven**, **TestNG**, and **Appium**, and supports:

- Local device execution
- Emulator and real-device execution
- BrowserStack cloud execution
- Functional testing
- Visual regression testing
- Media injection tests
- Extent reporting and screenshot capture

The framework follows the **Page Object Model (POM)** and keeps test logic, page actions, configuration, and reporting separated so the suite stays maintainable as it grows.

## What Is In This Framework

- `framework.base` handles common test setup and teardown.
- `framework.driver` creates and manages Appium sessions.
- `framework.pages` contains page objects for app screens.
- `framework.flows` contains reusable end-to-end business flows.
- `framework.config` and `framework.resolver` load runtime configuration.
- `framework.reports` manages ExtentReports and TestNG listeners.
- `framework.media` prepares and uploads files for media injection scenarios.
- `framework.utils` contains shared helpers for waits, screenshots, logging, data, and images.
- `tests.functional` contains sprint-based functional tests.
- `tests.visual` contains baseline comparison tests.

## Tech Stack

- Java 17
- Maven
- TestNG
- Appium Java Client 10.x
- BrowserStack Java SDK
- SnakeYAML
- Jackson
- Log4j 2
- ExtentReports

## Project Layout

```text
mySukoonMobileApp/
  src/main/java/framework/
    base/           base page and test support
    browserstack/   BrowserStack Local support
    config/         runtime config helpers
    driver/         driver creation and lifecycle
    media/         media upload/injection helpers
    pages/         app page objects
    reports/       report helpers for runtime code
    resolver/      device and app config resolution
    utils/         shared utilities
    validator/     runtime config validation

  src/test/java/
    framework/      test-side base classes, reports, utilities, services
    tests/functional/
    tests/visual/
    data/          JSON data loading helpers
    providers/     TestNG data providers

  src/test/resources/
    config/        YAML device definitions
    data/          app content and test payloads
    testdata/      login, health, media, and other fixture data
    visual/        baselines and generated visual artifacts

  testng.xml       TestNG suite definition
  pom.xml          Maven build definition
```

## Framework Architecture

### 1. Test Layer
Test classes live under `src/test/java/tests/...` and extend the shared base classes.

- `BaseTest` sets up the Appium driver, validates config, and handles teardown.
- `BaseVisualTest` extends `BaseTest` and adds full-screen visual comparison helpers.

### 2. Flow Layer
Reusable user journeys are placed in `framework.flows`.

Examples:

- `AuthFlow`
- `PolicyJourneyFlow`

### 3. Page Object Layer
Each screen has its own page object in `framework.pages`.

Examples:

- `WelcomePage`
- `DashboardPage`
- `ViewMotorPolicyPage`
- `ViewHealthPolicyPage`
- `HealthPolicyEmiratesIDPage`
- `HealthCardNumberPage`

### 4. Driver and Environment Layer
Driver creation is handled by `DriverFactory` and `DriverManager`.

- Local execution connects to `http://127.0.0.1:4723`
- BrowserStack execution uses the BrowserStack hub
- Emulator and real-device execution pull capabilities from YAML files

### 5. Reporting Layer
The framework uses:

- TestNG listener hooks
- ExtentReports
- Screenshot capture on failures
- BrowserStack session status updates

## Test Suite Organization

### Functional Tests
Functional tests are grouped by sprint and feature area.

Common group examples:

- `functional`
- `sprint1`
- `sprint2`
- `sprint3`
- Feature groups such as `healthpolicy`, `healthcard`, `dashboard`, `viewhealth`, `viewmotor`

### Visual Tests
Visual tests compare rendered screens against stored baselines.

Common group examples:

- `visual`
- `visual2`
- `visuals1`
- `upload1`

### TestNG Suite
`testng.xml` currently runs all classes under `tests.*` and uses:

- `framework.reports.TestListener`

## Supported Execution Modes

### 1. Local
Runs against a local Appium server.

Required system properties:

- `execution=local`
- `env=sit|uat|prod`
- `platform=android|ios`

Also required depending on platform:

- Android: `device` or `udid`
- iOS: `platformVersion`

### 2. Emulator
Uses `execution=emulator` and resolves capabilities from `src/test/resources/config/emulator-devices.yaml`.

### 3. Real Device
Uses `execution=real_device` and also resolves capabilities from `src/test/resources/config/emulator-devices.yaml`.

### 4. BrowserStack
Uses `execution=browserstack` and resolves capabilities from `src/test/resources/config/bsdevices.yaml`.

Required system properties:

- `execution=browserstack`
- `env=sit|uat|prod`
- `platform=android|ios`
- `device=<device key from YAML>`
- `osVersion=<platform version>`
- `bs.user=<BrowserStack username>` or `BROWSERSTACK_USERNAME`
- `bs.key=<BrowserStack access key>` or `BROWSERSTACK_ACCESS_KEY`

Optional BrowserStack properties:

- `local=true|false`
- `browserstack.localIdentifier=<id>`
- `debug=true|false`
- `video=true|false`
- `networkLogs=true|false`

## Configuration Files

### `src/test/resources/config.properties`
Used for email verification and Yopmail polling.

Keys:

- `yopmail.subject`
- `yopmail.sender`
- `yopmail.otp.regex`
- `yopmail.timeout.seconds`
- `yopmail.poll.interval.seconds`
- `yopmail.email.prefix`

### `src/test/resources/config/emulator-devices.yaml`
Contains local emulator and real-device capability definitions.

It defines:

- Project names
- App identifiers by environment
- Android device profiles
- iOS device profiles

### `src/test/resources/config/bsdevices.yaml`
Contains BrowserStack project and device mappings.

It defines:

- BrowserStack project name
- App IDs per environment
- Android and iOS device entries

## App Binaries

For local execution, the framework expects app binaries under:

- `src/test/resources/apps/<env>/android/app.apk`
- `src/test/resources/apps/<env>/ios/app.app`

The environment name comes from `-Denv`.

## Running Tests

Run the commands below from the `mySukoonMobileApp` directory:

```bash
cd mySukoonMobileApp
```

### Run the full suite

```bash
mvn test \
  -Dexecution=browserstack \
  -Dplatform=android \
  -Ddevice=pixel_8_pro \
  -DosVersion=14.0 \
  -Denv=sit \
  -Dbs.user=<browserstack-username> \
  -Dbs.key=<browserstack-access-key>
```

### Run a local Android test

```bash
mvn test \
  -Dexecution=local \
  -Dplatform=android \
  -Denv=sit \
  -Ddevice=medium_phone_api_36
```

### Run a local iOS test

```bash
mvn test \
  -Dexecution=local \
  -Dplatform=ios \
  -DplatformVersion=17.0 \
  -Denv=sit \
  -Ddevice=iphone_15_simulator
```

### Run on BrowserStack

```bash
mvn test \
  -Dexecution=browserstack \
  -Dplatform=ios \
  -Ddevice=iphone_15 \
  -DosVersion=17 \
  -Denv=sit \
  -Dbs.user=<browserstack-username> \
  -Dbs.key=<browserstack-access-key>
```

### Run on Emulator

```bash
mvn test \
  -Dexecution=emulator \
  -Dplatform=android \
  -Ddevice=medium_phone_api_36 \
  -Denv=sit
```

### Run on Real Device

```bash
mvn test \
  -Dexecution=real_device \
  -Dplatform=android \
  -Ddevice=samsung_galaxy_s24 \
  -Denv=sit
```

### Run a specific group

```bash
mvn test -Dgroups=healthpolicy
```

### Run a specific feature set

```bash
mvn test -Dgroups="functional,sprint2,healthcard"
```

## Reporting and Artifacts

### Functional Run Output

- ExtentReports test report
- Failure screenshots
- BrowserStack session status
- App lifecycle cleanup after each test

### Visual Run Output

Visual tests write comparison artifacts under:

- `src/test/resources/visual/actual`
- `src/test/resources/visual/cropped`
- `src/test/resources/visual/normalized`
- `src/test/resources/visual/diff`

### Media Injection Output

Media tests prepare files through the media helper layer and verify them on the device using pull-file checks.

## Visual Testing Flow

Visual tests compare the current screen against a stored baseline.

The flow is:

1. Capture the current screen
2. Crop the captured image
3. Crop or normalize the baseline
4. Compare baseline vs actual
5. Attach cropped images and diff output to the report

The framework supports:

- `figma` baselines
- `real` baselines

## Data Files

The repository uses JSON and fixture data for repeatable test inputs.

Examples:

- `src/test/resources/data/sukoon-content.json`
- `src/test/resources/data/purchase.json`
- `src/test/resources/data/carouselData.json`
- `src/test/resources/testdata/data/loginUsers.json`
- `src/test/resources/testdata/data/healthPdf.json`
- `src/test/resources/testdata/data/healthManual.json`
- `src/test/resources/testdata/data/healthImage.json`
- `test-data/sit/users/users.json`
- `src/test/resources/test-data/sit/users/users.json`

## Common Framework Utilities

The framework includes reusable helpers for:

- Waits and synchronization
- Screenshot capture
- Locator handling
- JSON and file utilities
- Email retrieval and OTP parsing
- Image crop and resize operations
- Logging
- Test name generation

## Notes on BrowserStack Local

If `-Dlocal=true` is enabled for BrowserStack execution, the suite can start and stop BrowserStack Local automatically through the base suite hooks.

## Extending the Framework

When adding a new screen or feature:

1. Create or update the page object under `framework.pages`
2. Add reusable business steps to `framework.flows` if the journey is shared
3. Keep test cases under the right sprint or feature package
4. Add or update JSON/YAML test data instead of hardcoding values
5. Add assertions and report steps so failures are easy to diagnose

## Contribution Guidelines

- Keep page objects focused on screen actions and screen assertions.
- Put repeated journeys in flows instead of duplicating them in tests.
- Prefer config-driven device and environment selection.
- Add or update test data files when behavior changes.
- Keep test names and descriptions readable so reports remain useful.

## Troubleshooting

- If `execution` is missing, the suite will fail validation immediately.
- If `env` is missing, configuration validation will stop the run.
- BrowserStack runs require `device`, `osVersion`, `bs.user`, and `bs.key`.
- Local runs require either `device` or `udid` for Android, and `platformVersion` for iOS.
- If a YAML device key is not found, confirm the value matches the YAML entry exactly.

## Reference Files

- [Maven build file](/Users/ashgupta39/Library/CloudStorage/OneDrive-PublicisGroupe/Documents/MobilePlatformsTestAutomation/mySukoonMobileApp/pom.xml)
- [TestNG suite](/Users/ashgupta39/Library/CloudStorage/OneDrive-PublicisGroupe/Documents/MobilePlatformsTestAutomation/mySukoonMobileApp/testng.xml)
- [Local and real-device YAML](/Users/ashgupta39/Library/CloudStorage/OneDrive-PublicisGroupe/Documents/MobilePlatformsTestAutomation/mySukoonMobileApp/src/test/resources/config/emulator-devices.yaml)
- [BrowserStack YAML](/Users/ashgupta39/Library/CloudStorage/OneDrive-PublicisGroupe/Documents/MobilePlatformsTestAutomation/mySukoonMobileApp/src/test/resources/config/bsdevices.yaml)
- [Runtime config](/Users/ashgupta39/Library/CloudStorage/OneDrive-PublicisGroupe/Documents/MobilePlatformsTestAutomation/mySukoonMobileApp/src/test/resources/config.properties)
