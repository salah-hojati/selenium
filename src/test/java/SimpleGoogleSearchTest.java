

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SimpleGoogleSearchTest {

    public static void main(String[] args) {
        // Setup ChromeDriver automatically - no manual download needed!
        WebDriverManager.chromedriver().setup();
        
        // Configure Chrome options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        
        // Create driver instance
        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            // Navigate to Google
            driver.get("https://www.google.com");
            System.out.println("Page title: " + driver.getTitle());
            
            // Find search box and enter query
            WebElement searchBox = wait.until(
                ExpectedConditions.elementToBeClickable(By.name("q")));
            
            searchBox.sendKeys("Selenium WebDriver");
            searchBox.sendKeys(Keys.ENTER);
            
            // Wait for results and verify
            wait.until(ExpectedConditions.titleContains("Selenium WebDriver"));
            System.out.println("Search results title: " + driver.getTitle());
            
            // Verify results are displayed
            WebElement results = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("search")));
            
            System.out.println("Search successful! Results displayed: " + results.isDisplayed());
            
        } catch (Exception e) {
            System.out.println("Test failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close browser
            driver.quit();
            System.out.println("Browser closed successfully!");
        }
    }
}