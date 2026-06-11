package core;

import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import utils.Log;

public class BaseTest {

    protected DriverManager driverManager;

    @BeforeSuite
    public void beforeSuite() {

        Log.info(
                "========== BEFORE SUITE =========="
        );
    }

    @AfterSuite
    public void afterSuite() {

        Log.info(
                "========== AFTER SUITE =========="
        );
    }

    @BeforeTest
    public void beforeTest() {

        Log.info(
                "----- BEFORE TEST -----"
        );
    }

    @AfterTest
    public void afterTest() {

        Log.info(
                "----- AFTER TEST -----"
        );
    }

    @BeforeClass
    public void beforeClass() {

        Log.info(
                "----- BEFORE CLASS -----"
        );
    }

    @AfterClass
    public void afterClass() {

        Log.info(
                "----- AFTER CLASS -----"
        );
    }

    @BeforeMethod(alwaysRun = true)
    public void setup() {

        Log.info(
                "----- BEFORE METHOD -----"
        );

        Log.info(
                "[BaseTest] Start Browser"
        );

        driverManager = new DriverManager(
                TestSetting.getBrowser(),
                TestSetting.isRemote()
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        Log.info(
                "[BaseTest] Quit Driver"
        );

        DriverManager.quitDriver();

        Log.info(
                "========== AFTER METHOD =========="
        );
    }

    @Step("{stepDescription}")
    protected void logStep(
            String stepDescription
    ) {

        String message =
                Thread.currentThread().getId()
                        + " - "
                        + stepDescription;

        System.out.println(message);

        Log.info(message);
    }

    @Step("Verify condition is true: {message}")
    protected void verifyTrue(
            boolean condition,
            String message
    ) {

        Log.info(
                "Verify True: "
                        + message
        );

        Assert.assertTrue(condition, message);
    }

    @Step("Verify equals - {message}")
    protected void verifyEquals(
            Object actual,
            Object expected,
            String message
    ) {

        Log.info(
                "Verify Equals | Actual: "
                        + actual
                        + " | Expected: "
                        + expected
        );

        Assert.assertEquals(
                actual,
                expected,
                message
        );
    }
}