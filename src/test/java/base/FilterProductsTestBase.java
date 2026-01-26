package base;

import enums.ProductSort;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import pages.HomePage;

public class FilterProductsTestBase extends TestBase{

    protected HomePage homePage;

    @BeforeMethod
    public void login() {
        homePage = loginPage.loginStandardUser();
    }

    @DataProvider(name = "sortOptions")
    public static Object[][] sortOptions() {
        return new Object[][]{
                {ProductSort.NAME_A_TO_Z, 0},
                {ProductSort.NAME_Z_TO_A, 1},
                {ProductSort.PRICE_LOW_TO_HIGH, 2},
                {ProductSort.PRICE_HIGH_TO_LOW, 3}
        };
    }
}
