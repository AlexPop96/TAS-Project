package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;

public class LoginPage {

    private final WebDriver driver;
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By loginErrorMessage = By.xpath("//div[@class='error-message-container error']");
    private final By closeButton = By.xpath("//div[@class='error-message-container error']//button");

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void setUsernameField(String username){
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
    }

    public void setPasswordField(String password){
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLoginButton(){
        driver.findElement(loginButton).click();
    }


    public void attemptLogin(String username, String password){
        setUsernameField(username);
        setPasswordField(password);
        clickLoginButton();
    }

    public HomePage loginValid(String username, String password){
        attemptLogin(username, password);
        return new HomePage(driver);
    }

    public HomePage loginStandardUser(){
        return loginValid(
        ConfigReader.get("user.standard.username"),
        ConfigReader.get("user.password")
        );
    }

    public void loginLockedUser(){
        attemptLogin(
                ConfigReader.get("user.locked.username"),
                ConfigReader.get("user.password")
        );
    }

    public void loginWithWrongPassword(){
        attemptLogin(
                ConfigReader.get("user.standard.username"),
                ConfigReader.get("user.fake.password")
        );
    }

    public String getErrorMessage(){
        return driver.findElement(loginErrorMessage).getText();
    }

    public void closeModal(){
        driver.findElement(closeButton).click();
    }

    public boolean isLoginButtonDisplayed(){
        return driver.findElement(loginButton).isDisplayed();
    }

    public boolean isErrorMessageDisplayed() {
        return !driver.findElements(loginErrorMessage).isEmpty();
    }
}
