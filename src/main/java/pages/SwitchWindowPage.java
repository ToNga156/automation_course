package pages;

import constants.FileConstans;
import org.openqa.selenium.By;

import java.util.Set;

class SwitchWindowLocator {
    public static final By TAB_SEPARATE = By.xpath("//a[text()='Open New Seperate Windows']");
    public static final By TAB_MULTIPLE = By.xpath("//a[text()='Open Seperate Multiple Windows']");
    public static final By BTN_CLICK1 = By.xpath("//button[text()='    click   ']");
    public static final By BTN_CLICK2 = By.xpath("//button[text()='click']");
    public static final By BTN_CLICK3 = By.xpath("//button[text()='click ']");
}

public class SwitchWindowPage extends BasePage {

    public SwitchWindowPage() {
        super();
    }

    public void openPage(String url) {
        driver.get(url);
    }

    public String getCurrentWindowHandle() {
        return driver.getWindowHandle();
    }

    public void switchWindowByTitle(String expectedTitle) {
        Set<String> allWindows = driver.getWindowHandles();

        for (String window : allWindows) {
            driver.switchTo().window(window);

            String currentTitle = driver.getTitle();

            if (currentTitle.equals(expectedTitle)) {
                break;
            }
        }
    }

    public void closeAllWindowsExceptParent(String parentWindow) {
        Set<String> allWindows = driver.getWindowHandles();

        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                driver.close();
            }
        }

        driver.switchTo().window(parentWindow);
    }

    public void clickOpenNewWindow() {
        clickElement(SwitchWindowLocator.BTN_CLICK1, FileConstans.MEDIUM_TIMEOUT);
    }

    public void openSeparateWindowTab() {
        clickElement(SwitchWindowLocator.TAB_SEPARATE, FileConstans.MEDIUM_TIMEOUT);
    }

    public void clickOpenSeparateWindow() {
        clickElement(SwitchWindowLocator.BTN_CLICK2, FileConstans.MEDIUM_TIMEOUT);
    }

    public void openMultipleWindowTab() {
        clickElement(SwitchWindowLocator.TAB_MULTIPLE, FileConstans.MEDIUM_TIMEOUT);
    }

    public void clickOpenMultipleWindows() {
        clickElement(SwitchWindowLocator.BTN_CLICK3, FileConstans.MEDIUM_TIMEOUT);
    }

    public String getCurrentTitle() {
        return driver.getTitle();
    }
}