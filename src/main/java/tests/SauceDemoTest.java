package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.BaseTest;

public class SauceDemoTest extends BaseTest {

    @Test
    public void completeOrderTest() {

        try {

            LoginPage loginPage = new LoginPage(driver);
            InventoryPage inventoryPage = new InventoryPage(driver);
            CartPage cartPage = new CartPage(driver);
            CheckoutPage checkoutPage = new CheckoutPage(driver);
            CheckoutCompletePage completePage = new CheckoutCompletePage(driver);

            // Login
            loginPage.login("standard_user", "secret_sauce");

            // Verify Login
            Assert.assertEquals(
                    inventoryPage.getPageTitle(),
                    "Products"
            );

            // Add products
            inventoryPage.addProductsToCart();

            // Go to cart
            inventoryPage.goToCart();

            // Verify items
            Assert.assertTrue(cartPage.isBackpackDisplayed());
            Assert.assertTrue(cartPage.isBikeLightDisplayed());

            // Checkout
            cartPage.clickCheckout();

            checkoutPage.enterCheckoutInfo(
                    "Naresh",
                    "QA",
                    "411001"
            );

            checkoutPage.finishOrder();

            // Verify order confirmation
            Assert.assertEquals(
                    completePage.getConfirmationMessage(),
                    "Thank you for your order!"
            );

            System.out.println("Test Passed Successfully");

        } catch (Exception e) {

            System.out.println("Test Failed: " + e.getMessage());
            Assert.fail();
        }
    }
}