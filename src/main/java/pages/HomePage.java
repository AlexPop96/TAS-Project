package pages;

import enums.InventoryItem;
import enums.ProductSort;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By titleText = By.cssSelector("div[class='app_logo']");
    private final By menuButton = By.cssSelector("button[id='react-burger-menu-btn']");
    private final By logoutButton = By.id("logout_sidebar_link");
    private final By cartButton = By.cssSelector("div[id='shopping_cart_container']");
    private final By filterDropdown = By.cssSelector("select[data-test='product-sort-container']");
    private final By cartBadge = By.cssSelector("span.shopping_cart_badge");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public String getTitleText(){
        return driver.findElement(titleText).getText();
    }

    public void openMenu(){
        wait.until(ExpectedConditions.elementToBeClickable(menuButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton));
    }

    public LoginPage logoutOption(){
        openMenu();
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        return new LoginPage(driver);
    }

    public CartPage openCart(){
        driver.findElement(cartButton).click();
        return new CartPage(driver);
    }

    public void addToCart(InventoryItem item) {
        driver.findElement(By.cssSelector("button[data-test='" + item.getAddToCartDataTest() + "']")).click();
    }

    public void removeFromCart(InventoryItem item) {
        driver.findElement(By.cssSelector("button[data-test='" + item.getRemoveDataTest() + "']")).click();
    }

    public ProductPage openProduct(InventoryItem item) {
        By productLink = By.xpath(
                "//div[@data-test='inventory-item-name' and normalize-space()='"
                        + item.getDisplayName() + "']"
        );
        driver.findElement(productLink).click();
        return new ProductPage(driver);
    }


    public void selectFromDropdown(ProductSort option) {
        getDropdown().selectByValue(option.value());
    }

    public int getSelectedDropdownIndex() {
        Select dropdown = getDropdown();
        return dropdown.getOptions().indexOf(dropdown.getFirstSelectedOption());
    }

    public String getSelectedDropdownText() {
        return getDropdown().getFirstSelectedOption().getText();
    }

    private Select getDropdown() {
        return new Select(driver.findElement(filterDropdown));
    }

    public boolean isCartBadgeDisplayed(){
        return !driver.findElements(cartBadge).isEmpty();
    }

    public int getCartBadgeCount(){
        return Integer.parseInt(driver.findElement(cartBadge).getText());
    }

    public boolean isFilterDropdownDisplayed() {
        return !driver.findElements(filterDropdown).isEmpty();
    }
}
