package cart;

import base.TestBase;
import enums.InventoryItem;
import jdk.jfr.Description;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;

import static org.testng.Assert.*;

public class CartTest extends TestBase {

    @Test
    @Description("Add and remove a product from the cart")
    public void addAndRemoveProduct(){
        HomePage homePage = loginPage.loginStandardUser();
        homePage.addToCart(InventoryItem.BACKPACK);
        CartPage cartPage = homePage.openCart();
        assertTrue(cartPage.isItemInCart(InventoryItem.BACKPACK));
        cartPage.removeItem(InventoryItem.BACKPACK);
        assertFalse(cartPage.isItemInCart(InventoryItem.BACKPACK));
    }

    @Test
    @Description("Add and remove a product from the home page. Check if the product is not in cart")
    public void removeProductFromHomePageShouldUpdateCart(){
        HomePage homePage = loginPage.loginStandardUser();
        homePage.addToCart(InventoryItem.BOLT_TSHIRT);
        homePage.removeFromCart(InventoryItem.BOLT_TSHIRT);
        CartPage cartPage = homePage.openCart();
        assertFalse(cartPage.isItemInCart(InventoryItem.BOLT_TSHIRT));
    }
}
