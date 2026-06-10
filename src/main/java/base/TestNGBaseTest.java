package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class TestNGBaseTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {
        setup();
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod() {
        teardown();
    }
}