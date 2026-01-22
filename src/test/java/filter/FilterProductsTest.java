package filter;

import base.TestBase;
import enums.ProductSort;
import jdk.jfr.Description;
import org.testng.annotations.Test;
import pages.HomePage;

import static org.testng.Assert.*;

public class FilterProductsTest extends TestBase {

    @Test
    @Description("Filter products based on options from dropdown.")
    public void selectOptionTest() {
        HomePage homePage = loginPage.loginStandardUser();
        homePage.selectFromDropdown(ProductSort.PRICE_HIGH_TO_LOW);
        assertEquals(homePage.getSelectedDropdownText(), ProductSort.PRICE_HIGH_TO_LOW.text(), "Selection by text failed");
        homePage.selectFromDropdown(ProductSort.NAME_Z_TO_A);
        assertEquals(homePage.getSelectedDropdownIndex(), 1, "Dropdown index mismatch");
    }
}
