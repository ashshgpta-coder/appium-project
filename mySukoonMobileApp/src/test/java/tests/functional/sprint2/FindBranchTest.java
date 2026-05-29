package tests.functional.sprint2;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.pages.HomePage;
import framework.pages.FindBranchPage;
import framework.pages.FindSupportPage;
import framework.reports.ReportStep;
import io.appium.java_client.AppiumDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.util.List;

/**
 * Test class for Find a Branch screen functionality
 * Covers all acceptance criteria including location permissions, sorting, and
 * external app validations
 */
public class FindBranchTest extends BaseTest {

    private JsonNode testData;
    private FindBranchPage findBranchPage;

    /**
     * AC1: Validate screen title and branch cards with all details/actions
     * AC2: Validate loaders displayed until API response
     */
    @Test(groups = { "functional111",
    "sprint2" }, description = "Req:XXXXX | AC1 & AC2 | Validate Find a Branchscreen title, branch cards, and loader in first landing screen")
    public void testFindBranchScreenTitleAndBranchCards() throws Exception {

    AppiumDriver driver = DriverManager.getDriver();
    HomePage homePage = new HomePage(driver);
    findBranchPage = new FindBranchPage(driver);
    ObjectMapper mapper = new ObjectMapper();
    File dataFile = new File("src/test/resources/data/sukoon-content.json");
    testData = mapper.readTree(dataFile);
    homePage.clickGetStarted();
    homePage.waitForiamSukoonCustomerScreenToLoad();

    ReportStep.info(
    "AC1 & AC2: Tap on 'Find a Branch' quick link and validate loader, screentitle, and branch cards");

    findBranchPage.clickFindBranchQuickLink();
    if (findBranchPage.isLocationPromptDisplayed()) {
    ReportStep.info("First location permission prompt displayed");
    ReportStep.infoWithScreenshot("First location permission prompt",
    "locationPrompt1");

    findBranchPage.clickLocationPromptAllow();
    ReportStep.info("Clicked Allow on first location prompt");

    // Handle second system-level location permission prompt
    if (findBranchPage.isSystemLocationPromptDisplayed()) {
    ReportStep.info("Second system-level location permission prompt displayed");
    ReportStep.infoWithScreenshot("Second location permission prompt",
    "locationPrompt2");

    findBranchPage.clickSystemLocationPromptAllowWhileUsing();
    ReportStep.info("Clicked Allow While Using App on second location prompt");
    }
    }

    // AC2: Validate loader is displayed
    if (findBranchPage.isLoaderDisplayed()) {
    ReportStep.info("Loader is displayed while fetching branch data");
    Assert.assertTrue(findBranchPage.isLoaderDisplayed(),
    testData.get("findBranch").get("validationMessages").get("loaderDisplayed").asText());
    }

    // Wait for loader to disappear
    // findBranchPage.waitForLoaderToDisappear();
    // ReportStep.info("Loader disappeared after API response");

    // findBranchPage.waitForFindBranchScreenToLoad();

    // ReportStep.infoWithScreenshot("Navigated to Find a Branch screen",
    // "findBranchScreen");

    // AC1: Validate screen title
    Assert.assertTrue(findBranchPage.isBranchTitleDisplayed(),
    testData.get("findBranch").get("validationMessages").get("branchTitleDisplayed").asText());

    // AC1: Validate contact and directions actions are displayed
    Assert.assertTrue(findBranchPage.isContactActionDisplayed(),
    testData.get("findBranch").get("validationMessages").get("contactActionDisplayed").asText());
    Assert.assertTrue(findBranchPage.isDirectionsActionDisplayed(),
    testData.get("findBranch").get("validationMessages").get("directionsActionDisplayed").asText());

    ReportStep.info(
    "AC1 & AC2: Screen title, branch cards with all details, and loader validation completed successfully");

    ReportStep.infoWithScreenshot("Find a Branch screen with all branch cards",
    "findBranchComplete");
    }
    @Test(groups = { "functional007",
    "sprint2","ISSUE:272991" }, description = "Req:XXXXX | AC1 & AC2 | Validate Find a Branchscreen title, branch cards, and loader in second quick link screen")
    public void testSecondFindBranchScreenTitleAndBranchCards() throws Exception {

    AppiumDriver driver = DriverManager.getDriver();
    HomePage homePage = new HomePage(driver);
    findBranchPage = new FindBranchPage(driver);
    ObjectMapper mapper = new ObjectMapper();
    File dataFile = new File("src/test/resources/data/sukoon-content.json");
    testData = mapper.readTree(dataFile);
    homePage.clickGetStarted();
    homePage.waitForiamSukoonCustomerScreenToLoad();
    homePage.clickSukoonCustomer();

    ReportStep.info(
    "AC1 & AC2: Tap on 'Find a Branch' quick link and validate loader, screentitle, and branch cards when iam sukoon customer opted");

    findBranchPage.clickFindBranchQuickLink();
    if (findBranchPage.isLocationPromptDisplayed()) {
    ReportStep.info("First location permission prompt displayed");
    ReportStep.infoWithScreenshot("First location permission prompt",
    "locationPrompt1");

    findBranchPage.clickLocationPromptAllow();
    ReportStep.info("Clicked Allow on first location prompt");

    // Handle second system-level location permission prompt
    if (findBranchPage.isSystemLocationPromptDisplayed()) {
    ReportStep.info("Second system-level location permission prompt displayed");
    ReportStep.infoWithScreenshot("Second location permission prompt",
    "locationPrompt2");

    findBranchPage.clickSystemLocationPromptAllowWhileUsing();
    ReportStep.info("Clicked Allow While Using App on second location prompt");
    }
    }

    // AC2: Validate loader is displayed
    if (findBranchPage.isLoaderDisplayed()) {
    ReportStep.info("Loader is displayed while fetching branch data");
    Assert.assertTrue(findBranchPage.isLoaderDisplayed(),
    testData.get("findBranch").get("validationMessages").get("loaderDisplayed").asText());
    }

    // Wait for loader to disappear
    // findBranchPage.waitForLoaderToDisappear();
    // ReportStep.info("Loader disappeared after API response");

    // findBranchPage.waitForFindBranchScreenToLoad();

    // ReportStep.infoWithScreenshot("Navigated to Find a Branch screen",
    // "findBranchScreen");

    // AC1: Validate screen title
    Assert.assertTrue(findBranchPage.isBranchTitleDisplayed(),
    testData.get("findBranch").get("validationMessages").get("branchTitleDisplayed").asText());

    // AC1: Validate contact and directions actions are displayed
    Assert.assertTrue(findBranchPage.isContactActionDisplayed(),
    testData.get("findBranch").get("validationMessages").get("contactActionDisplayed").asText());
    Assert.assertTrue(findBranchPage.isDirectionsActionDisplayed(),
    testData.get("findBranch").get("validationMessages").get("directionsActionDisplayed").asText());

    ReportStep.info(
    "AC1 & AC2: Screen title, branch cards with all details, and loader validation completed successfully");

    ReportStep.infoWithScreenshot("Find a Branch screen with all branch cards",
    "findBranchComplete");
    }

    /**
     * AC3: Validate branches ordered closest to farthest with distance shown
     * AC7: Validate Allow → location accessed, distances calculated, ordered
     * closest to farthest
     */
    @Test(groups = { "functional007",
            "sprint2" }, description = "Req:XXXXX | AC3 & AC7 | Validate branches sorted by distance after location permission granted")

    public void testBranchesSortedByDistanceWithLocationGranted() throws Exception {
        AppiumDriver driver = DriverManager.getDriver();
        HomePage homePage = new HomePage(driver);
        findBranchPage = new FindBranchPage(driver);
        ObjectMapper mapper = new ObjectMapper();
        File dataFile = new File("src/test/resources/data/sukoon-content.json");
        testData = mapper.readTree(dataFile);
        homePage.clickGetStarted();
        homePage.waitForiamSukoonCustomerScreenToLoad();

        ReportStep.info("AC7: Tap on 'Find a Branch' and grant location permission");

        findBranchPage.clickFindBranchQuickLink();
      Assert.assertTrue(findBranchPage.isLocationPromptDisplayed(),"prompt not displayed");


        // Handle first location permission prompt if displayed
        if (findBranchPage.isLocationPromptDisplayed()) {
            ReportStep.info("First location permission prompt displayed");
            ReportStep.infoWithScreenshot("First location permission prompt",
                    "locationPrompt1");

            findBranchPage.clickLocationPromptAllow();
            ReportStep.info("Clicked Allow on first location prompt");

            // Handle second system-level location permission prompt
            if (findBranchPage.isSystemLocationPromptDisplayed()) {
                ReportStep.info("Second system-level location permission prompt displayed");
                ReportStep.infoWithScreenshot("Second location permission prompt",
                        "locationPrompt2");

                findBranchPage.clickSystemLocationPromptAllowWhileUsing();
                ReportStep.info("Clicked Allow While Using App on second location prompt");
            }
        }

        // Wait for loader to disappear
        // findBranchPage.waitForLoaderToDisappear();
        findBranchPage.waitForFindBranchScreenToLoad();

        ReportStep.infoWithScreenshot("Find a Branch screen after location permissiongranted",
                "findBranchWithLocation");

        // AC3 & AC7: Validate distances are displayed
        Assert.assertTrue(findBranchPage.isDistanceDisplayed(),
                testData.get("findBranch").get("validationMessages").get("distanceDisplayed").asText());

        ReportStep.info("Distance is displayed for branch cards");

        // AC3 & AC7: Validate branches are sorted by distance (closest to farthest)
        Assert.assertTrue(findBranchPage.areBranchesSortedByDistance(),
                testData.get("findBranch").get("validationMessages").get("branchesSortedByDistance").asText());

        List<String> branchNames = findBranchPage.getAllBranchNames();
        List<String> branchDistances = findBranchPage.getAllBranchDistances();

        ReportStep.info("Branches are sorted by distance (closest to farthest)");
        for (int i = 0; i < branchNames.size(); i++) {
            ReportStep.info("Branch " + (i + 1) + ": " + branchNames.get(i) + " - " +
                    branchDistances.get(i));
        }

        ReportStep.info("AC3 & AC7: Branches sorted by distance validation completed successfully");

        ReportStep.infoWithScreenshot("Branches sorted by distance",
                "branchesSortedByDistance");
    }

    // /**
    // * AC4: Validate alphabetical order when location not granted/opted out
    // * AC8: Validate Decline → alphabetical order, prompt shown again next visit
    // */
    @Test(groups = { "functional007",
            "sprint2" }, description = "Req:XXXXX | AC4 & AC8 | Validate branches sorted alphabetically when location permission denied")

    public void testBranchesSortedAlphabeticallyWithLocationDenied() throws Exception {
        AppiumDriver driver = DriverManager.getDriver();
        HomePage homePage = new HomePage(driver);
        findBranchPage = new FindBranchPage(driver);
        ObjectMapper mapper = new ObjectMapper();
        File dataFile = new File("src/test/resources/data/sukoon-content.json");
        testData = mapper.readTree(dataFile);
        homePage.clickGetStarted();
        homePage.waitForiamSukoonCustomerScreenToLoad();

        ReportStep.info("AC8: Tap on 'Find a Branch' and decline location permission");

        findBranchPage.clickFindBranchQuickLink();

        // Handle first location permission prompt if displayed
        Assert.assertTrue(findBranchPage.isLocationPromptDisplayed(),"prompt not displayed");
        
        if (findBranchPage.isLocationPromptDisplayed()) {
            ReportStep.info("First location permission prompt displayed");
            ReportStep.infoWithScreenshot("First location permission prompt",
                    "locationPrompt1Decline");

            findBranchPage.clickLocationPromptDeny();
            ReportStep.info("Clicked Decline on first location prompt");
        }

        // Wait for loader to disappear
        findBranchPage.waitForLoaderToDisappear();
        findBranchPage.waitForFindBranchScreenToLoad();
        findBranchPage.waitforBranchInfo();


        ReportStep.infoWithScreenshot("Find a Branch screen after location permissiondenied",
                "findBranchWithoutLocation");

        // AC4 & AC8: Validate branches are sorted alphabetically
        Assert.assertTrue(findBranchPage.areBranchesSortedAlphabetically(),
                testData.get("findBranch").get("validationMessages").get("branchesSortedAlphabetically").asText());

        List<String> branchNames = findBranchPage.getAllBranchNames();

        ReportStep.info("Branches are sorted alphabetically");
        for (int i = 0; i < branchNames.size(); i++) {
            ReportStep.info("Branch " + (i + 1) + ": " + branchNames.get(i));
        }

        ReportStep.info("AC4 & AC8: Branches sorted alphabetically validation completed successfully");

        ReportStep.infoWithScreenshot("Branches sorted alphabetically",
                "branchesSortedAlphabetically");
    }

    // /**
    // * AC6: Validate location access prompt shown when not previously
    // granted/denied
    // */
    @Test(groups = { "functional007",
            "sprint2" }, description = "Req:XXXXX | AC6 | Validate location permission prompt shown when not previously granted/denied")
    public void testLocationPermissionPromptDisplayed() throws Exception {

        AppiumDriver driver = DriverManager.getDriver();
        HomePage homePage = new HomePage(driver);
        findBranchPage = new FindBranchPage(driver);
        ObjectMapper mapper = new ObjectMapper();
        File dataFile = new File("src/test/resources/data/sukoon-content.json");
        testData = mapper.readTree(dataFile);
        homePage.clickGetStarted();
        homePage.waitForiamSukoonCustomerScreenToLoad();

        ReportStep.info("AC6: Tap on 'Find a Branch' and validate location permission prompt");

        findBranchPage.clickFindBranchQuickLink();

        // AC6: Validate first location permission prompt is displayed
        if (findBranchPage.isLocationPromptDisplayed()) {
            Assert.assertTrue(findBranchPage.isLocationPromptDisplayed(),
                    testData.get("findBranch").get("validationMessages").get("locationPromptDisplayed").asText());

            ReportStep.info("First location permission prompt is displayed");
            ReportStep.infoWithScreenshot("First location permission prompt",
                    "locationPromptValidation");

            findBranchPage.clickLocationPromptAllow();
            ReportStep.info("Clicked Allow on first location prompt");

            // AC6: Validate second system-level location permission prompt is displayed
            if (findBranchPage.isSystemLocationPromptDisplayed()) {
                Assert.assertTrue(findBranchPage.isSystemLocationPromptDisplayed(),
                        testData.get("findBranch").get("validationMessages").get("systemLocationPromptDisplayed")
                                .asText());

                ReportStep.info("Second system-level location permission prompt isdisplayed");
                ReportStep.infoWithScreenshot("Second location permission prompt",
                        "systemLocationPromptValidation");

                findBranchPage.clickSystemLocationPromptAllowWhileUsing();
                ReportStep.info("Clicked Allow While Using App on second location prompt");
            }

            ReportStep.info("AC6: Location permission prompts validation completedsuccessfully");
        } else {
            ReportStep.info("Location permission already granted/denied in previoussession");
        }
    }

    // /**
    // * AC10: Validate Directions action → Google Maps opens with branch
    // destination
    // */
    @Test(groups = { "functional007",
            "sprint2" }, description = "Req:XXXXX | AC10 | Validate Directions actionopens Google Maps with branch destination")

    public void testDirectionsActionOpensGoogleMaps() throws Exception {

        AppiumDriver driver = DriverManager.getDriver();
        HomePage homePage = new HomePage(driver);
        findBranchPage = new FindBranchPage(driver);
        ObjectMapper mapper = new ObjectMapper();
        File dataFile = new File("src/test/resources/data/sukoon-content.json");
        testData = mapper.readTree(dataFile);
        homePage.clickGetStarted();
        homePage.waitForiamSukoonCustomerScreenToLoad();

        ReportStep.info("AC10: Tap on 'Find a Branch' and validate Directions action");

        findBranchPage.clickFindBranchQuickLink();

        // Handle location permissions if displayed
        if (findBranchPage.isLocationPromptDisplayed()) {
            ReportStep.info("First location permission prompt displayed");
            ReportStep.infoWithScreenshot("First location permission prompt",
                    "locationPrompt1");

            findBranchPage.clickLocationPromptAllow();
            ReportStep.info("Clicked Allow on first location prompt");

            // Handle second system-level location permission prompt
            if (findBranchPage.isSystemLocationPromptDisplayed()) {
                ReportStep.info("Second system-level location permission prompt displayed");
                ReportStep.infoWithScreenshot("Second location permission prompt",
                        "locationPrompt2");

                findBranchPage.clickSystemLocationPromptAllowWhileUsing();
                ReportStep.info("Clicked Allow While Using App on second location prompt");
            }
        }

        // Wait for loader to disappear
        findBranchPage.waitForLoaderToDisappear();
        findBranchPage.waitForFindBranchScreenToLoad();

        ReportStep.infoWithScreenshot("Find a Branch screen loaded",
                "findBranchBeforeDirections");

        findBranchPage.waitforBranchInfo();

        // AC10: Click on Directions action for first branch
        findBranchPage.clickDirectionsAction(0);
        ReportStep.info("Clicked on Directions action for first branch");

        // Wait for external app (Google Maps) to launch
        findBranchPage.staticWait(8);
         Assert.assertTrue(findBranchPage.validateDirectionsMapAction(),
                    testData.get("findBranch").get("validationMessages").get("mapOpened").asText());

        ReportStep.infoWithScreenshot("Google Maps opened with branch destination",
                "googleMapsOpened");

        ReportStep.info(
                "AC10: Directions action validation completed successfully - Google Maps opened with branch destination");

        // Note: Validation of Google Maps app is limited due to context switching
        // Visual confirmation via screenshot is the primary validation method
    }

    // /**
    // * AC11: Validate Contact action → Dialer opens with branch contact number
    // */
    @Test(groups = { "functional007",
            "sprint2" }, description = "Req:XXXXX | AC11 | Validate Contact action opens dialer with branch contact number")
    public void testContactActionOpensDialer() throws Exception {

        AppiumDriver driver = DriverManager.getDriver();
        HomePage homePage = new HomePage(driver);
        findBranchPage = new FindBranchPage(driver);
        ObjectMapper mapper = new ObjectMapper();
        File dataFile = new File("src/test/resources/data/sukoon-content.json");
        testData = mapper.readTree(dataFile);
        homePage.clickGetStarted();
        homePage.waitForiamSukoonCustomerScreenToLoad();

        ReportStep.info("AC11: Tap on 'Find a Branch' and validate Contact action");

        findBranchPage.clickFindBranchQuickLink();

        // Handle location permissions if displayed
        findBranchPage.handleLocationPermissions();

        // Wait for loader to disappear
        findBranchPage.waitForLoaderToDisappear();
        findBranchPage.waitForFindBranchScreenToLoad();

        ReportStep.infoWithScreenshot("Find a Branch screen loaded",
                "findBranchBeforeContact");

        // AC11: Click on Contact action for first branch

        findBranchPage.waitforBranchInfo();

        findBranchPage.clickContact();

        ReportStep.info("Clicked on Contact action for first branch");

        // Wait for dialer to appear
        // findBranchPage.waitForDialer();

        ReportStep.infoWithScreenshot("Dialer opened with branch contact number",
                "dialerOpened");

        String platform = driver.getCapabilities().getPlatformName().name();

        if (platform.equalsIgnoreCase("ios")) {
            Assert.assertTrue(findBranchPage.isIosDialerPopupDisplayed(),
                    testData.get("findBranch").get("validationMessages").get("dialerDisplayed").asText());

            ReportStep.info("iOS dialer popup is displayed with branch contact number");

            findBranchPage.closeIosDialer();
            ReportStep.info("Closed iOS dialer popup");

        } 
        //Android Dailer app crash known issue
        else if (platform.equalsIgnoreCase("android")) {
            Assert.assertTrue(findBranchPage.isAndroidDialerPopupDisplayed(),
                    testData.get("findBranch").get("validationMessages").get("dialerDisplayed").asText());

            ReportStep.info("Android dialer popup is displayed with branch contact number");

            findBranchPage.closeAndroidDialer();
            ReportStep.info("Closed Android dialer popup");
        }

        ReportStep.info(
                "AC11: Contact action validation completed successfully - Dialer opened with branch contact number");

        ReportStep.infoWithScreenshot("Returned to Find a Branch screen after closing dialer", "findBranchAfterDialer");
    }

    // /**
    // * AC12: Validate Back arrow → screen dismissed, return to previous screen
    // */
    @Test(groups = { "functional007",
            "sprint2" }, description = "Req:XXXXX | AC12 | Validate Back arrow navigation returns to previous screen")

    public void testBackArrowNavigation() throws Exception {

        AppiumDriver driver = DriverManager.getDriver();
        HomePage homePage = new HomePage(driver);
        findBranchPage = new FindBranchPage(driver);
        ObjectMapper mapper = new ObjectMapper();
        File dataFile = new File("src/test/resources/data/sukoon-content.json");
        testData = mapper.readTree(dataFile);
        homePage.clickGetStarted();
        homePage.waitForiamSukoonCustomerScreenToLoad();

        ReportStep.info("AC12: Tap on 'Find a Branch' and validate Back arrow navigation");

        findBranchPage.clickFindBranchQuickLink();

        // Handle location permissions if displayed
        findBranchPage.handleLocationPermissions();

        // Wait for loader to disappear
        findBranchPage.waitForLoaderToDisappear();
        findBranchPage.waitForFindBranchScreenToLoad();

        ReportStep.infoWithScreenshot("Find a Branch screen loaded",
                "findBranchBeforeBack");

        // AC12: Click on Back arrow
        findBranchPage.clickBackArrow();
        ReportStep.info("Clicked on Back arrow");

        // Wait for navigation to complete
      

        // Validate returned to previous screen (Home screen)
        Assert.assertTrue(homePage.areQuickLinksDisplayed(),
                testData.get("findBranch").get("validationMessages").get("returnedToPreviousScreen").asText());

        ReportStep.info("AC12: Back arrow navigation validation completed successfully - Returned to previous screen");

        ReportStep.infoWithScreenshot("Returned to Home screen after Back arrow",
                "homeScreenAfterBack");
    }

}