package enums;

import org.openqa.selenium.By;

public enum CheckoutInformationEnums {

    FIRST_NAME(By.id("first-name")),
    LAST_NAME(By.id("last-name")),
    POSTAL_CODE(By.id("postal-code"));

    private final By locator;

    CheckoutInformationEnums(By locator){
        this.locator = locator;
    }

    public By locator(){
        return locator;
    }
}
