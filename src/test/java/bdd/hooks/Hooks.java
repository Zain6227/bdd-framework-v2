package bdd.hooks;

import base.BaseTest;
import drivers.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.Logger;
import utils.LoggerUtils;
import utils.ScreenshotUtils;

public class Hooks {

    private static final Logger logger =
            LoggerUtils.getLogger(Hooks.class);

    private final BaseTest baseTest = new BaseTest();

    @Before
    public void beforeScenario(Scenario scenario) {

        logger.info(
                "========================================");
        logger.info(
                "Starting Scenario : {}",
                scenario.getName());
        logger.info(
                "========================================");

        baseTest.setup();
    }

    @After
    public void afterScenario(Scenario scenario) {

        logger.info(
                "Scenario Status : {}",
                scenario.getStatus());

        if (scenario.isFailed()) {

            logger.error(
                    "Scenario FAILED : {}",
                    scenario.getName());

            String screenshot =
                    ScreenshotUtils.capture(
                            DriverFactory.getDriver(),
                            scenario.getName());

            logger.error(
                    "Screenshot saved : {}",
                    screenshot);
        }

        logger.info(
                "========================================");
        logger.info(
                "Finished Scenario : {}",
                scenario.getName());
        logger.info(
                "========================================");

        baseTest.teardown();
    }
}