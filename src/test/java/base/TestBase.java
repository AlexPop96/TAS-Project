package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;
import pages.*;
import utils.ConfigReader;
import java.util.HashMap;
import java.util.Map;

public class TestBase {

    protected WebDriver driver;
    protected LoginPage loginPage;
    protected String baseUrl;

    @BeforeClass
    public void setUp() {
        baseUrl = ConfigReader.get("base.url");
        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        if (headless) {
            options.addArguments("--headless=new");
        }

        // Stability & UX options
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--ignore-certificate-errors");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-default-apps");
        options.addArguments("--no-first-run");
        options.addArguments("--no-default-browser-check");
        options.addArguments("--disable-search-engine-choice-screen");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-extensions");
        options.addArguments("--password-store=basic");
        options.addArguments("--disable-blink-features=PasswordCredential");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-features=PasswordCheck,AutofillAssistant,PasswordManagerOnboarding");
        options.addArguments("--incognito");
        options.addArguments("--guest");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        driver.get(baseUrl);
        loginPage = new LoginPage(driver);
    }

    protected void openBaseUrl(){
        driver.get(baseUrl);
    }

    @BeforeMethod
    public void resetState() {
        driver.manage().deleteAllCookies();
        openBaseUrl();
        loginPage = new LoginPage(driver);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
