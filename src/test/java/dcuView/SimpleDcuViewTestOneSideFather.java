package dcuView;

import com.SeleniumUtils;
import com.dto.dcuViewDto.Birth;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SimpleDcuViewTestOneSideFather {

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
            SeleniumUtils.fillLoginForm(driver,wait,"9LLD","1234");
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
            SeleniumUtils.fillTextField(driver,wait, Birth.personName.getValue(),Birth.personName.getId());

            SeleniumUtils.fillTextField(driver,wait,"محمدی","personFname");
            SeleniumUtils.fillTextField(driver,wait,"1390/5/8","dateOfBirthSun");
            SeleniumUtils.select(driver,wait,"1","religionKind");
           // fillTextField(driver,wait,"1","birthPlaceService");
            SeleniumUtils.fillTextField(driver,wait,"936","birthGeoSerial");


            SeleniumUtils.fillTextReadOnly(driver,wait,"تهران","birthPlaceService");

            //  fillTextField(driver,wait,"1","birthGeoDesc");//نام محل تولد:
           // fillTextField(driver,wait,"1","foreignStateName");
          //  fillTextField(driver,wait,"1","foreignCityName");
            SeleniumUtils.select(driver,wait,"1","announcerRelationCode");
            SeleniumUtils.select(driver,wait,"1","birthRegstSourceCode");
            SeleniumUtils. select(driver,wait,"1","singleTwinTripleCode");
            SeleniumUtils.fillTextField(driver,wait,"22:00","timeOfBirth");
          //  fillTextField(driver,wait,"1","moludSeqCode");
            SeleniumUtils.fillTextField(driver,wait,"936","sanadPrepGeoSerial");
            //fillTextField(driver,wait,"1","sanadPrepGeoDesc");
            SeleniumUtils.select(driver,wait,"15|ش","hozehCodeKind");
          //  fillTextField(driver,wait,"1362/01/01","sanadPrepDate");//	تاريخ تنظيم سند:
            SeleniumUtils.fillTextField(driver,wait,"333","sanadSeri");
            SeleniumUtils.fillTextField(driver,wait,"333333","sanadSrno");
            SeleniumUtils.fillTextField(driver,wait,"333","shenasnameSeri");
            SeleniumUtils.fillTextField(driver,wait,"333333","shenasnameSrno");
            SeleniumUtils.fillTextField(driver,wait,"333","gavahiSeri");
            SeleniumUtils.fillTextField(driver,wait,"333333","gavahiSrno");
            SeleniumUtils. fillTextField(driver,wait,"936","addressGeoSerial");
        //    fillTextField(driver,wait,"1","addressGeoDesc");
       //     fillTextField(driver,wait,"1","shenasnameNo");
       //     fillTextField(driver,wait,"1362/01/01","shenasnameIssueDate");
       //     fillTextField(driver,wait,"711","sanadIssueOffice");
            SeleniumUtils.fillTextField(driver,wait,"تلا لبیل ل","remarks");
       //     fillTextField(driver,wait,"1234567890","personZipCode");
            SeleniumUtils.fillTextField(driver,wait,"تهران","personAddress");

         // fillTextField(driver,wait,"1","mamoorId");
        //  fillTextField(driver,wait,"1","subAncrRelationCode1");

            SeleniumUtils.fillTextField(driver,wait,"2580088431","fatherNin");
            SeleniumUtils.fillTextField(driver,wait,"سمیه","ئخفاثقأشئث");
            SeleniumUtils.fillTextField(driver,wait,"13680406","fatherDateOfBirth");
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


}