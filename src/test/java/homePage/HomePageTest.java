package homePage;

import base.TestBase;
import enums.InventoryItem;
import jdk.jfr.Description;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;

import static org.testng.Assert.*;

public class HomePageTest extends TestBase {

    @Test
    @Description("User remains logged in after page refresh")
    public void sessionPersistsAfterRefresh(){
        HomePage homePage = loginPage.loginStandardUser();
        assertTrue(homePage.getTitleText().contains("Swag Labs"), "User should be logged in before refresh");

        driver.navigate().refresh();

        HomePage refreshedHomePage = new HomePage(driver);

        assertTrue(refreshedHomePage.getTitleText().contains("Swag Labs"), "User should remain logged in after page refresh");
    }

    @Test
    @Description("Cart badge updates correctly when adding and removing a product")
    public void cartBadgeUpdatesCorrectly() {

        HomePage homePage = loginPage.loginStandardUser();

        homePage.addToCart(InventoryItem.ONESIE);
        assertTrue(homePage.isCartBadgeDisplayed(), "Cart badge should be displayed after adding product");
        assertEquals(homePage.getCartBadgeCount(), 1, "Cart badge count should be 1");

        homePage.removeFromCart(InventoryItem.ONESIE);
        assertFalse(homePage.isCartBadgeDisplayed(), "Cart badge should not be displayed after removing product");
    }

    @Test
    @Description("Continue shopping from cart returns user to products page")
    public void continueShoppingFromCart() {

        HomePage homePage = loginPage.loginStandardUser();
        homePage.addToCart(InventoryItem.BACKPACK);

        CartPage cartPage = homePage.openCart();
        HomePage homePageAfterContinue = cartPage.continueShopping();

        assertTrue(
                homePageAfterContinue.isFilterDropdownDisplayed(),
                "Products page should display sort dropdown"
        );
    }
}
