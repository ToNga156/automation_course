package pages;

import constants.FileConstans;
import org.openqa.selenium.By;

class FramesLocator extends CommonLocators {
    public static final By FRAME_SINGLE = By.id("singleframe");
    public static final By TXT_INPUT = By.xpath("//input[@type='text']");
    public static final By TAB_IFRAME_WITHIN_IFRAME = By.xpath("//a[text()='Iframe with in an Iframe']");
    public static final By FRAME_PARENT = By.xpath("//iframe[@src='MultipleFrames.html']");
    public static final By FRAME_CHILD = By.xpath("//div[@class='iframe-container']//iframe");
}

public class FramesPage extends BasePage {
    public FramesPage() {
        super();
    }

    public void openPage(String url) {
        driver.get(url);
    }

    public void switchToSingleFrame() {
        driver.switchTo().frame(
            getElement(FramesLocator.FRAME_SINGLE, FileConstans.MEDIUM_TIMEOUT)
        );
    }

    public void openIframeWithinIframeTab() {
        clickElement(FramesLocator.TAB_IFRAME_WITHIN_IFRAME, FileConstans.MEDIUM_TIMEOUT);
    }

    public void switchToParentFrame() {
        driver.switchTo().frame(
            getElement(FramesLocator.FRAME_PARENT, FileConstans.MEDIUM_TIMEOUT)
        );
    }

    public void switchToChildFrame() {
        driver.switchTo().frame(
            getElement(FramesLocator.FRAME_CHILD, FileConstans.MEDIUM_TIMEOUT)
        );
    }

    public void inputText(String text) {
        sendKeys(FramesLocator.TXT_INPUT, text, FileConstans.MEDIUM_TIMEOUT);
    }

    public String getInputText() {
        return getElement(FramesLocator.TXT_INPUT, FileConstans.MEDIUM_TIMEOUT).getAttribute("value");
    }

    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }
}