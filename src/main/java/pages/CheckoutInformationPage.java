package pages;

import enums.CheckoutInformationEnums;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class CheckoutInformationPage {

    private final WebDriver driver;
    private final By continueButton = By.xpath("//input[@id='continue']");
    private final By checkoutPageMessage = By.xpath("//span[@data-test='title']");

    public CheckoutInformationPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getCheckoutPageMessage(){
        return driver.findElement(checkoutPageMessage).getText();
    }

    public CheckoutInformationPage fillField(CheckoutInformationEnums field, String value){
        driver.findElement(field.locator()).clear();
        driver.findElement(field.locator()).sendKeys(value);
        return this;
    }

    public CheckoutInformationPage fillFields(Map<CheckoutInformationEnums, String> data) {
        fillField(CheckoutInformationEnums.FIRST_NAME, data.get(CheckoutInformationEnums.FIRST_NAME));
        fillField(CheckoutInformationEnums.LAST_NAME, data.get(CheckoutInformationEnums.LAST_NAME));
        fillField(CheckoutInformationEnums.POSTAL_CODE, data.get(CheckoutInformationEnums.POSTAL_CODE));
        return this;
    }

    public CheckoutOverviewPage clickContinueButton(){
        driver.findElement(continueButton).click();
        return new CheckoutOverviewPage(driver);
    }
}
