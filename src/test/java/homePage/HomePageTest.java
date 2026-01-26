package homePage;

import base.TestBase;
import jdk.jfr.Description;
import org.testng.annotations.Test;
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
}
