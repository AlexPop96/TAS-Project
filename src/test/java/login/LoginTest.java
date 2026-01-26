package login;

import base.TestBase;
import jdk.jfr.Description;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.ConfigReader;

import static org.testng.Assert.*;

public class LoginTest extends TestBase {

    @Test
    @Description("Login in with standard user")
    public void loginTestSuccessful(){
        HomePage homePage = loginPage.loginStandardUser();
        assertTrue(homePage.getTitleText().contains("Swag Labs"), "Home page title should contain 'Swag Labs'");
    }

    @Test
    @Description("Logout from application")
    public void logoutTestSuccessful(){
        HomePage homePage = loginPage.loginStandardUser();
        LoginPage loginPageAfterLogout = homePage.logoutOption();
        assertTrue(loginPageAfterLogout.isLoginButtonDisplayed(), "Login button should be displayed after logout");
    }

    @Test
    @Description("Try to login with empty username")
    public void loginWithEmptyUsername() {
        loginPage.attemptLogin("", ConfigReader.get("user.password"));

        assertTrue(loginPage.getErrorMessage().contains("Epic sadface: Username is required"),
                "Expected username required error");
    }

    @Test
    @Description("Try to login with empty password")
    public void loginWithEmptyPassword() {
        loginPage.attemptLogin(ConfigReader.get("user.standard.username"), "");

        assertTrue(loginPage.getErrorMessage().contains("Epic sadface: Password is required"),
                "Expected password required error");
    }

    @Test
    @Description("Try to login with wrong password")
    public void loginTestFailed() {
        loginPage.loginWithWrongPassword();
        assertTrue(loginPage.getErrorMessage().contains(
                "Epic sadface: Username and password do not match any user in this service"), "Text not found");
    }

    @Test
    @Description("Try to login with locked user")
    public void loginLockedUserFail() {
        loginPage.loginLockedUser();
        assertTrue(loginPage.getErrorMessage().contains(
                "Epic sadface: Sorry, this user has been locked out."), "Text not found");
        loginPage.closeModal();
    }

    @Test
    @Description("Clear login error massage using X button")
    public void clearLoginErrorMessage(){
        loginPage.attemptLogin("", ConfigReader.get("user.password"));

        assertTrue(loginPage.getErrorMessage().contains("Epic sadface: Username is required"),
                "Expected username required error");

        loginPage.closeModal();

        assertFalse(loginPage.isErrorMessageDisplayed(),
                "Error message should be cleared after clicking X");
    }


}