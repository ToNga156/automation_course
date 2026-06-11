package utils;

import core.DriverManager;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerTest implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        Log.error(
                "Test Failed: "
                        + result.getName()
        );

        if (DriverManager.getDriver() != null) {

            Helper.captureScreenshot(
                    result.getName() + "_FAILED"
            );
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        Log.info(
                "Test Passed: "
                        + result.getName()
        );
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        Log.warn(
                "Test Skipped: "
                        + result.getName()
        );
    }
}