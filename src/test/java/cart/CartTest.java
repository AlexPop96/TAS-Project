package cart;

import base.TestBase;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class CartTest extends TestBase {

    @Test
    //Add and remove product from the cart (4)
    public void addAndRemoveProduct(){
        homePage = loginPage.loginAsStandardUser();
        homePage.addItemToCart();
        cartPage = homePage.viewCart();
        assertEquals(cartPage.getItemName(), "Sauce Labs Backpack", "Text not found");
        cartPage.removeItemFromCart();
    }
}
