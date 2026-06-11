package tests;

import org.testng.annotations.Test;

import core.BaseTest;
import pages.LazadaPage;

public class LazadaTest extends BaseTest {

    @Test(groups = {"critical"})
    public void addProductToCartSuccessfully() {

        LazadaPage lazadaPage = new LazadaPage();

        logStep("Open Lazada");
        lazadaPage.openPage("https://www.lazada.vn/");

        logStep("Search product");
        lazadaPage.searchProduct("iphone");

        logStep("Close Catcha if exist");
        lazadaPage.closeCaptchaIfExist();

        logStep("Open product with highest discount");
        String selectedProductName = lazadaPage.openProductWithHighestDiscount();

        logStep("Add product to cart");
        lazadaPage.addToCart();

        logStep("Open cart");
        lazadaPage.openCart();

        logStep("Verify product added successfully");
        verifyTrue(lazadaPage.isProductDisplayedInCart(selectedProductName), "Verify product displayed in cart");
    }
}