package filter;

import base.FilterProductsTestBase;
import enums.ProductSort;
import jdk.jfr.Description;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class FilterProductsTest extends FilterProductsTestBase {

    @Test(dataProvider = "sortOptions")
    @Description("Filter products using dropdown and verify text + index")
    public void filterProducts(ProductSort sort, int expectedIndex) {
        homePage.selectFromDropdown(sort);

        assertEquals(homePage.getSelectedDropdownText(), sort.text(), "Dropdown text mismatch");
        assertEquals(homePage.getSelectedDropdownIndex(), expectedIndex, "Dropdown index mismatch");
    }
}

