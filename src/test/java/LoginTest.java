import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {

    // Declared at class level so every test method AND tearDown() can access
    // the same browser instance created in setUp().
    private WebDriver driver;

    // Target page under test.
    private static final String LOGIN_URL = "https://practicetestautomation.com/practice-test-login/";

    @BeforeEach
    public void setUp() {
        // WebDriverManager automatically downloads and configures the correct
        // ChromeDriver binary that matches the installed Chrome version.
        // This avoids manually downloading drivers and fixing PATH issues.
        WebDriverManager.chromedriver().setup();

        // Launch a real Chrome browser window.
        driver = new ChromeDriver();

        // Navigate to the login page before every test, so each test starts
        // from a clean, known state.
        driver.get(LOGIN_URL);
    }

    @AfterEach
    public void tearDown() {
        // Always close the browser after each test, otherwise Chrome windows
        // pile up in the background after multiple test runs.
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testSuccessfulLogin() {
        // --- Arrange: locate the form elements using the IDs found via Inspect ---
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        // --- Act: fill the form with VALID credentials and submit ---
        usernameField.sendKeys("student");
        passwordField.sendKeys("Password123");
        submitButton.click();

        // --- Assert: verify login actually succeeded ---
        // Option 1: check the URL changed to the success page.
        String currentUrl = driver.getCurrentUrl();
        assertEquals("https://practicetestautomation.com/logged-in-successfully/", currentUrl,
                "URL should redirect to the logged-in-successfully page");

        // Option 2: check the success heading text is displayed.
        WebElement successHeading = driver.findElement(By.className("post-title"));
        assertEquals("Logged In Successfully", successHeading.getText(),
                "Success heading text should confirm the login");
    }

    @Test
    public void testInvalidUsername() {
        // --- Arrange ---
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        // --- Act: fill the form with an INVALID username on purpose ---
        usernameField.sendKeys("wronguser");
        passwordField.sendKeys("Password123");
        submitButton.click();

        // --- Assert: verify the error message is shown ---
        WebElement errorMessage = driver.findElement(By.id("error"));
        assertTrue(errorMessage.isDisplayed(), "Error message should be visible");
        assertEquals("Your username is invalid!", errorMessage.getText(),
                "Error text should say the username is invalid");
    }
}
