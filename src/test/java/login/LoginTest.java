package login;

import base.TestBase;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

import static org.testng.Assert.*;

public class LoginTest extends TestBase {

    @Test
    //Login with standard user and log out (1, 7)
    public void loginTestSuccessful(){
        HomePage homePage = loginPage.loginStandardUser();
        assertTrue(homePage.getTitleText().contains("Swag Labs"), "Text not found");
        LoginPage loginPageAfterLogout = homePage.logoutOption();
        assertTrue(loginPageAfterLogout.isLoginButtonDisplayed(), "You are not logged out");
    }

    @Test
    //Login with wrong password (2)
    public void loginTestFailed() {
        loginPage.loginWithWrongPassword();
        assertTrue(loginPage.getErrorMessage().contains(
                "Epic sadface: Username and password do not match any user in this service"), "Text not found");
    }

    @Test
    //Login with locked-out-user(3)
    public void loginLockedUserFail() {
        loginPage.loginLockedUser();
        assertTrue(loginPage.getErrorMessage().contains(
                "Epic sadface: Sorry, this user has been locked out."), "Text not found");
        loginPage.closeModal();
    }
}