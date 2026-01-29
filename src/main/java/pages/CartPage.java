package pages;

import enums.InventoryItem;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    private final WebDriver driver;

    private final By checkoutButton = By.id("checkout");
    private final By continueShoppingButton = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isItemInCart(InventoryItem item) {
        By locator = By.xpath(
                "//div[@data-test='inventory-item-name' and normalize-space()='" + item.getDisplayName() + "']"
        );
        return !driver.findElements(locator).isEmpty();
    }

    public void removeItem(InventoryItem item) {
        driver.findElement(By.cssSelector("button[data-test='" + item.getRemoveDataTest() + "']")).click();
    }

    public CheckoutInformationPage clickCheckoutButton() {
        driver.findElement(checkoutButton).click();
        return new CheckoutInformationPage(driver);
    }

    public HomePage continueShopping(){
        driver.findElement(continueShoppingButton).click();
        return new HomePage(driver);
    }
}
