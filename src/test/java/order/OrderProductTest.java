package order;

import base.TestBase;
import enums.CheckoutInformationEnums;
import enums.InventoryItem;
import jdk.jfr.Description;
import org.testng.annotations.Test;
import pages.*;

import java.util.Map;

import static org.testng.Assert.*;

public class OrderProductTest extends TestBase {

    @Test
    @Description("Complete an order for one product")
    public void completeOrderOfAProduct() {
        Map<CheckoutInformationEnums, String> checkoutData = Map.of(
                CheckoutInformationEnums.FIRST_NAME, "Alex",
                CheckoutInformationEnums.LAST_NAME, "Pop",
                CheckoutInformationEnums.POSTAL_CODE, "437295"
        );
        HomePage homePage = loginPage.loginStandardUser();

        ProductPage productPage = homePage.openProduct(InventoryItem.FLEECE_JACKET);
        assertTrue(productPage.isBackToProductsEnable(), "Button is not enable!");

        productPage.addProduct();

        CartPage cartPage = homePage.openCart();
        assertTrue(cartPage.isItemInCart(InventoryItem.FLEECE_JACKET), "Expected item to be present in cart!");

        CheckoutInformationPage checkoutInformationPage = cartPage.clickCheckoutButton();
        assertTrue(checkoutInformationPage.getCheckoutPageMessage().contains("Checkout: Your Information"), "Checkout information title mismatch");

        CheckoutOverviewPage checkoutOverviewPage = checkoutInformationPage
                .fillFields(checkoutData)
                .clickContinueButton();

        assertTrue(checkoutOverviewPage.getShippingInformation().contains("Free Pony Express Delivery!"), "Shipping information mismatch");

        CheckoutCompletePage checkoutCompletePage = checkoutOverviewPage.clickFinishButton();
        assertTrue(checkoutCompletePage.getCompleteOrderMessage().contains("Thank you for your order!"), "Complete order message mismatch");

        checkoutCompletePage.backHomeButton();
    }
}
