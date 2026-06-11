package pages;

import constants.FileConstans;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;

class ResizableLocator extends CommonLocators {

    public static final By BOX_RESIZABLE =
            By.id("resizable");

    public static final By HANDLE_RESIZABLE =
            By.xpath("//div[@id='resizable']//div[contains(@class,'ui-resizable-se')]");

}

public class ResizablePage extends BasePage {

    public ResizablePage() {

        super();
    }

    public void openPage(String url) {

        driver.get(url);
    }

    public void resizeBox(
            int xOffset,
            int yOffset
    ) {

        WebElement resizeHandle = getElement(
                ResizableLocator.HANDLE_RESIZABLE,
                FileConstans.MEDIUM_TIMEOUT
        );

        Actions actions = new Actions(driver);

        actions
                .dragAndDropBy(
                        resizeHandle,
                        xOffset,
                        yOffset
                )
                .perform();
    }

    public int getResizableWidth() {

        return getElement(
                ResizableLocator.BOX_RESIZABLE,
                FileConstans.MEDIUM_TIMEOUT
        )
                .getSize()
                .getWidth();
    }

    public int getResizableHeight() {

        return getElement(
                ResizableLocator.BOX_RESIZABLE,
                FileConstans.MEDIUM_TIMEOUT
        )
                .getSize()
                .getHeight();
    }
}