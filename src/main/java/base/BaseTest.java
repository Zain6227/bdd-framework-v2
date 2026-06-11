package base;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import drivers.DriverFactory;
import utils.LoggerUtils;

public class BaseTest {

    private static final Logger logger =
            LoggerUtils.getLogger(BaseTest.class);

            //ok
    protected WebDriver driver;

    public void setup() {

        logger.info("Launching Browser");
        driver = DriverFactory.initDriver();
    }

    public void teardown() {

        logger.info("Closing Browser");
        DriverFactory.quitDriver();
    }
}