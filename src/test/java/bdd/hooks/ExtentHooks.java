package bdd.hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import drivers.DriverFactory;
import utils.ScreenshotUtils;

import drivers.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import reports.ExtentManager;
import utils.ScreenshotUtils;

public class ExtentHooks {

private static final ExtentReports extent =
        ExtentManager.getExtentReports();

    private static final ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();

@Before
public void beforeScenario(Scenario scenario) {

    System.out.println(
            "Creating Extent Test: "
                    + scenario.getName());

    test.set(
            extent.createTest(
                    scenario.getName()));
}

@After
public void afterScenario(Scenario scenario) {

    if (scenario.isFailed()) {

       String screenshotPath =
        ScreenshotUtils.capture(
                DriverFactory.getDriver(),
                scenario.getName());

        test.get().fail("Scenario Failed");

        try {
            test.get().addScreenCaptureFromPath(
                    screenshotPath);
        } catch (Exception e) {
            e.printStackTrace();
        }

    } else {

        test.get().pass("Scenario Passed");
    }

    extent.flush();
}
}