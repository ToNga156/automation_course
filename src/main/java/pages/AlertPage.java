package pages;

import constants.FileConstans;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

class AlertLocator extends CommonLocators {
    public static final By TAB_ALERT_OK = By.xpath("//a[text()='Alert with OK ']");
    public static final By TAB_ALERT_OK_CANCEL = By.xpath("//a[text()='Alert with OK & Cancel ']");
    public static final By TAB_ALERT_TEXTBOX = By.xpath("//a[text()='Alert with Textbox ']");
    public static final By BTN_ALERT_OK = By.xpath("//button[contains(text(),'click the button to display an  alert box:')]");
    public static final By BTN_ALERT_OK_CANCEL = By.xpath("//button[contains(text(),'click the button to display a confirm box')]");
    public static final By BTN_ALERT_TEXTBOX = By.xpath("//button[contains(text(),'click the button to demonstrate the prompt box')]");
    public static final By TXT_CONFIRM_RESULT = By.id("demo");
    public static final By TXT_PROMPT_RESULT = By.id("demo1");
}

public class AlertPage extends BasePage {
    public AlertPage() {
        super();
    }

    public void openPage(String url) {
        driver.get(url);
    }

    public void openAlertWithOk() {
        clickElement(AlertLocator.BTN_ALERT_OK, FileConstans.MEDIUM_TIMEOUT);
    }

    public String getAlertText() {
        Alert alert = driver.switchTo().alert();
        return alert.getText();
    }

    public void acceptAlert() {
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    public void openAlertWithOkAndCancelTab() {
        clickElement(AlertLocator.TAB_ALERT_OK_CANCEL, FileConstans.MEDIUM_TIMEOUT);
    }

    public void openAlertWithOkAndCancel() {
        clickElement(AlertLocator.BTN_ALERT_OK_CANCEL, FileConstans.MEDIUM_TIMEOUT);
    }

    public void dismissAlert() {
        Alert alert = driver.switchTo().alert();
        alert.dismiss();
    }

    public String getConfirmResultText() {
        return getElement(AlertLocator.TXT_CONFIRM_RESULT, FileConstans.MEDIUM_TIMEOUT).getText();
    }

    public void openAlertWithTextboxTab() {
        clickElement(AlertLocator.TAB_ALERT_TEXTBOX, FileConstans.MEDIUM_TIMEOUT);
    }

    public void openAlertWithTextbox() {
        clickElement(AlertLocator.BTN_ALERT_TEXTBOX, FileConstans.MEDIUM_TIMEOUT);
    }

    public void enterTextToAlert(String text) {
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(text);
        alert.accept();
    }

    public String getPromptResultText() {
        return getElement(AlertLocator.TXT_PROMPT_RESULT, FileConstans.MEDIUM_TIMEOUT).getText();
    }
}