package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import base.TestNGBaseTest;
import dataproviders.LoginDataProvider;
import drivers.DriverFactory;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends TestNGBaseTest {

    @Test(
    dataProvider = "loginData",
    dataProviderClass = LoginDataProvider.class
)
public void verifyLogin(String username,
                        String password) {

    DriverFactory.getDriver().get(ConfigReader.get("url"));

    LoginPage login = new LoginPage(DriverFactory.getDriver());

    login.enterUsername(username);
    login.enterPassword(password);
    login.clickSubmit();
}

}