package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import core.DriverManager;

class CommonLocators {

}

public class BasePage {

    protected WebDriver driver;

    public BasePage() {

        this.driver = DriverManager.getWebDriver();
    }

    public void openPage(String url) {

        driver.get(url);
    }

    protected WebElement waitForElementVisible(
            By locator,
            long timeoutInSeconds
    ) {

        return new WebDriverWait(
                driver,
                Duration.ofSeconds(timeoutInSeconds)
        ).until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    protected WebElement waitForElementClickable(
            By locator,
            long timeoutInSeconds
    ) {

        return new WebDriverWait(
                driver,
                Duration.ofSeconds(timeoutInSeconds)
        ).until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    protected boolean waitForElementInvisible(
            By locator,
            long timeoutInSeconds
    ) {

        return new WebDriverWait(
                driver,
                Duration.ofSeconds(timeoutInSeconds)
        ).until(
                ExpectedConditions.invisibilityOfElementLocated(locator)
        );
    }

    protected WebElement getElement(
            By locator,
            long timeoutInSeconds
    ) {

        return waitForElementVisible(
                locator,
                timeoutInSeconds
        );
    }

    protected void sendKeys(
            By locator,
            String text,
            long timeoutInSeconds
    ) {

        WebElement element =
                waitForElementVisible(
                        locator,
                        timeoutInSeconds
                );

        element.clear();

        element.sendKeys(text);
    }

    protected void clickElement(
            By locator,
            long timeoutInSeconds
    ) {

        waitForElementClickable(
                locator,
                timeoutInSeconds
        ).click();
    }

    private WebDriverWait getWait(
            long timeoutInSeconds
    ) {

        return new WebDriverWait(
                driver,
                Duration.ofSeconds(timeoutInSeconds)
        );
    }

    public WebElement findElement(
            By locator,
            long timeoutInSeconds
    ) {

        return getWait(timeoutInSeconds)
                .until(
                        ExpectedConditions.visibilityOfElementLocated(locator)
                );
    }

    public static void waitForPageToLoad(
            WebDriver driver,
            int timeoutInSeconds
    ) {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(timeoutInSeconds)
                );

        ExpectedCondition<Boolean> pageLoadCondition =
                new ExpectedCondition<Boolean>() {

                    public Boolean apply(WebDriver driver) {

                        return ((JavascriptExecutor) driver)
                                .executeScript(
                                        "return document.readyState"
                                )
                                .toString()
                                .equals("complete");
                    }
                };

        wait.until(pageLoadCondition);
    }

    public void executeJavaScript(
            String script,
            Object... args
    ) {

        JavascriptExecutor jsExecutor =
                (JavascriptExecutor) driver;

        jsExecutor.executeScript(script, args);
    }

    protected void executeJavaScript(
            String script
    ) {

        JavascriptExecutor jsExecutor =
                (JavascriptExecutor) driver;

        jsExecutor.executeScript(script);
    }
}