package pages;

import constants.FileConstans;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

class InteractionsLocator extends CommonLocators {

    public static final By BOX_DROPPABLE = By.xpath("//div[@id='droparea']");

    public static By IMG_ITEM(String itemId) {
        return By.xpath("//img[@id='" + itemId + "']");
    }
}

public class InteractionsPage extends BasePage {

    public InteractionsPage() {
        super();
    }

    public void openPage(String url) {
        driver.get(url);
    }

    public void dragAndDropItem(String itemId) {
        WebElement source = getElement(InteractionsLocator.IMG_ITEM(itemId), FileConstans.MEDIUM_TIMEOUT);
        WebElement target = getElement(InteractionsLocator.BOX_DROPPABLE, FileConstans.MEDIUM_TIMEOUT);

        Actions actions = new Actions(driver);

        actions
                .dragAndDrop(source, target)
                .build()
                .perform();
    }
}