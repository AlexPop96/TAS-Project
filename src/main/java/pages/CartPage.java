package pages;

import enums.InventoryItem;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    private final WebDriver driver;

    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isItemInCart(InventoryItem item) {
        By locator = By.xpath(
                "//div[@data-test='inventory-item-name' and normalize-space()='" + item.getDisplayName() + "']"
        );
        return !driver.findElements(locator).isEmpty();
    }

    public String getFirstItemName() {
        return driver.findElement(By.cssSelector("[data-test='inventory-item-name']")).getText();
    }

    public void removeItem(InventoryItem item) {
        driver.findElement(By.cssSelector("button[data-test='" + item.getRemoveDataTest() + "']")).click();
    }

    public CheckoutInformationPage clickCheckoutButton() {
        driver.findElement(checkoutButton).click();
        return new CheckoutInformationPage(driver);
    }
}
