package pages;

import constants.FileConstans;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

class LazadaLocator extends CommonLocators {
    public static final By TXT_SEARCH = By.xpath("//input[@placeholder='Search in Lazada']");

    public static final By BTN_SEARCH = By.xpath("//div[contains(@class,'search-box__search')]");

    public static final By LIST_PRODUCT = By.xpath("//div[@data-qa-locator='product-item']");

    public static final By TXT_PRODUCT_NAME = By.xpath(".//div[@class='RfADt']/a");

    public static final By TXT_DISCOUNT = By.xpath(".//span[contains(@class,'IcOsH')]");

    public static final By BTN_ADD_TO_CART = By.xpath("//button[contains(.,'Add to Cart')]");

    public static final By BTN_CART = By.xpath("//span[@class='cart-icon']");

    public static final By LIST_CART_PRODUCT = By.xpath("//div[@class='cart-item']");

    public static final By TXT_CART_PRODUCT_NAME = By.xpath("//div[@class='content']//a[1]");
    public static final By BTN_CLOSE_CATCHA = By.xpath("//div[@class='baxia-dialog-close']");
}

public class LazadaPage extends BasePage {

    public LazadaPage() {
        super();
    }

    public void openPage(String url) {
        driver.get(url);
    }

    public void searchProduct(String productName) {

        sendKeys(
                LazadaLocator.TXT_SEARCH,
                productName,
                FileConstans.MEDIUM_TIMEOUT
        );

        clickElement(
                LazadaLocator.BTN_SEARCH,
                FileConstans.MEDIUM_TIMEOUT
        );
    }

    public void closeCaptchaIfExist() {
        List<WebElement> captchaElements = driver.findElements(LazadaLocator.BTN_CLOSE_CATCHA);

        if (!captchaElements.isEmpty()) {
            captchaElements.get(0).click();
        }
    }

    public String openProductWithHighestDiscount() {
        List<WebElement> products = driver.findElements(LazadaLocator.LIST_PRODUCT);

        int maxDiscount = -1;
        WebElement selectedProduct = null;
        String selectedProductName = "";

        for (WebElement product : products) {
            List<WebElement> discountElements = product.findElements(LazadaLocator.TXT_DISCOUNT);

            if (discountElements.isEmpty()) {
                continue;
            }

            String discountText = discountElements.get(0)
                    .getText()
                    .replaceAll("[^0-9]", "")
                    .trim();

            if (discountText.isEmpty()) {
                continue;
            }

            int discountValue = Integer.parseInt(discountText);

            if (discountValue > maxDiscount) {
                maxDiscount = discountValue;
                selectedProduct = product.findElement(LazadaLocator.TXT_PRODUCT_NAME);
                selectedProductName = selectedProduct.getText().trim();
            }
        }

        if (selectedProduct == null) {
            throw new RuntimeException("Cannot find discounted product");
        }

        selectedProduct.click();

        return selectedProductName;
    }

    public void addToCart() {
        clickElement(LazadaLocator.BTN_ADD_TO_CART, FileConstans.LONG_TIMEOUT);
    }

    public void openCart() {
        clickElement(LazadaLocator.BTN_CART, FileConstans.MEDIUM_TIMEOUT);
    }

    public boolean isProductDisplayedInCart(String productName) {
        List<WebElement> cartProducts = driver.findElements(LazadaLocator.LIST_CART_PRODUCT);

        for (WebElement product : cartProducts) {
            String currentName = product.findElement(LazadaLocator.TXT_CART_PRODUCT_NAME).getText().trim();

            if (currentName.contains(productName)) {
                return true;
            }
        }

        return false;
    }
}