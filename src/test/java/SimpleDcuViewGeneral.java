import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SimpleDcuViewGeneral {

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
            driver.get("http://10.6.150.143:7002/dcuView/");
            System.out.println("Page title: " + driver.getTitle());
            fillLoginForm(driver,wait,"9LLD","1234");
             wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement understandButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.name("inner_btn")));
            understandButton.click();


             wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement link = wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("oneSideMenu")));

            link.click();

             link = wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("OneSideFatherNewRecord")));

            link.click();
            fillTextField(driver,wait,"بیسس","personName");
            fillTextField(driver,wait,"محمدی","personFname");
            fillTextField(driver,wait,"1390/5/8","dateOfBirthSun");
            select(driver,wait,"1","religionKind");
           // fillTextField(driver,wait,"1","birthPlaceService");
            fillTextField(driver,wait,"936","birthGeoSerial");


             fillTextReadOnly(driver,wait,"تهران","birthPlaceService");

            //  fillTextField(driver,wait,"1","birthGeoDesc");//نام محل تولد:
           // fillTextField(driver,wait,"1","foreignStateName");
          //  fillTextField(driver,wait,"1","foreignCityName");
            select(driver,wait,"1","announcerRelationCode");
            select(driver,wait,"1","birthRegstSourceCode");
            select(driver,wait,"1","singleTwinTripleCode");
            fillTextField(driver,wait,"22:00","timeOfBirth");
          //  fillTextField(driver,wait,"1","moludSeqCode");
            fillTextField(driver,wait,"936","sanadPrepGeoSerial");
            //fillTextField(driver,wait,"1","sanadPrepGeoDesc");
            select(driver,wait,"15|ش","hozehCodeKind");
          //  fillTextField(driver,wait,"1362/01/01","sanadPrepDate");//	تاريخ تنظيم سند:
            fillTextField(driver,wait,"333","sanadSeri");
            fillTextField(driver,wait,"333333","sanadSrno");
            fillTextField(driver,wait,"333","shenasnameSeri");
            fillTextField(driver,wait,"333333","shenasnameSrno");
            fillTextField(driver,wait,"333","gavahiSeri");
            fillTextField(driver,wait,"333333","gavahiSrno");
            fillTextField(driver,wait,"936","addressGeoSerial");
        //    fillTextField(driver,wait,"1","addressGeoDesc");
       //     fillTextField(driver,wait,"1","shenasnameNo");
       //     fillTextField(driver,wait,"1362/01/01","shenasnameIssueDate");
       //     fillTextField(driver,wait,"711","sanadIssueOffice");
            fillTextField(driver,wait,"تلا لبیل ل","remarks");
       //     fillTextField(driver,wait,"1234567890","personZipCode");
          fillTextField(driver,wait,"تهران","personAddress");

         // fillTextField(driver,wait,"1","mamoorId");
        //  fillTextField(driver,wait,"1","subAncrRelationCode1");

            fillTextField(driver,wait,"2580088431","fatherNin");
            fillTextField(driver,wait,"سمیه","ئخفاثقأشئث");
            fillTextField(driver,wait,"13680406","fatherDateOfBirth");
             wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.name("fatherNin")));

// Call the blur() method directly
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].blur();",
                    element);
       //     fillTextField(driver,wait,"2580138145","motherNin");

         //   fillTextField(driver,wait,"13801201","motherDateOfBirth");

       /*     fillTextField(driver,wait,"1","ancrName1");
            fillTextField(driver,wait,"1","ancrFname1");
            fillTextField(driver,wait,"1","ancrShenasNo1");
            fillTextField(driver,wait,"1","ancrOfficeCode1");
            fillTextField(driver,wait,"1","ancrHozehCodeKind1");
            fillTextField(driver,wait,"1","ancrAddress1");*/


     /*       fillTextField(driver,wait,"1","subAncrRelationCode2");
            fillTextField(driver,wait,"1","ancrNin2");
            fillTextField(driver,wait,"1","ancrName2");
            fillTextField(driver,wait,"1","ancrFname2");
            fillTextField(driver,wait,"1","ancrShenasNo2");
            fillTextField(driver,wait,"1","ancrOfficeCode2");
            fillTextField(driver,wait,"1","ancrHozehCodeKind2");
            fillTextField(driver,wait,"1","ancrAddress2");*/

/*
            fillTextField(driver,wait,"1","witnessNin1");
            fillTextField(driver,wait,"1","witnessName1");
            fillTextField(driver,wait,"1","witnessFname1");
            fillTextField(driver,wait,"1","witnessShenasNo1");
            fillTextField(driver,wait,"1","witnessOfficeCode1");
            fillTextField(driver,wait,"1","witnessHozehCodeKind1");
            fillTextField(driver,wait,"1","witnessAddress1");*/

        /*    fillTextField(driver,wait,"1","witnessNin2");
            fillTextField(driver,wait,"1","witnessName2");
            fillTextField(driver,wait,"1","witnessFname2");
            fillTextField(driver,wait,"1","witnessShenasNo2");
            fillTextField(driver,wait,"1","witnessOfficeCode2");
            fillTextField(driver,wait,"1","witnessHozehCodeKind2");
            fillTextField(driver,wait,"1","witnessAddress2");*/

            System.out.println("a");
        } catch (Exception e) {
            System.out.println("Test failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close browser
            driver.quit();
            System.out.println("Browser closed successfully!");
        }
    }

    private static void fillTextReadOnly(WebDriver driver, WebDriverWait wait, String value, String id) {


        WebElement birthPlaceInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.name(id)));

// Set value directly without removing readonly
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = '" + value + "';",
                birthPlaceInput);

    }

    private static void fillLoginForm(WebDriver driver, WebDriverWait wait, String userId, String password) {
        // Fill user ID
        WebElement userIdField = wait.until(ExpectedConditions.elementToBeClickable(
                By.name("userId")));
        userIdField.clear();
        userIdField.sendKeys(userId);
        System.out.println("Filled user ID: " + userId);

        // Fill password
        WebElement passwordField = driver.findElement(By.name("passwd"));
        passwordField.clear();
        passwordField.sendKeys(password);
        System.out.println("Filled password");

        // Click submit button
        WebElement submitButton = driver.findElement(By.cssSelector("input[type='submit'][value='تاييد']"));
        submitButton.click();
        System.out.println("Clicked submit button");
    }

    private static void fillTextField(WebDriver driver, WebDriverWait wait, String value, String id) {
        // Fill user ID
        WebElement userIdField = wait.until(ExpectedConditions.elementToBeClickable(
                By.name(id)));
        userIdField.clear();
        userIdField.sendKeys(value);

    }

    private static void select(WebDriver driver, WebDriverWait wait, String value, String id) {

//**************************************
        WebElement dropdown = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.name(id)));

        Select relationSelect = new Select(dropdown);

// Select by value attribute
        relationSelect.selectByValue(value);

    }
}