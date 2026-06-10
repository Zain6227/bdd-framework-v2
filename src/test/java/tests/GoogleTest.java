package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import base.TestNGBaseTest;

public class GoogleTest extends TestNGBaseTest {

    @Test(groups = {"parallel"})
    public void openGoogle() {

        driver.get("https://www.google.com");

        System.out.println(
                "Thread Id : "
                + Thread.currentThread().threadId());
    }
}