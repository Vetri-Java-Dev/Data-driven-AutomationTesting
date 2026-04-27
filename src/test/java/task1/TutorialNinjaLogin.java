package task1;

import java.time.Duration;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.*;

import jdk.internal.org.jline.utils.Log;

@Listeners(ListenerForTutorialNinja.class)
public class TutorialNinjaLogin {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    
    public static Logger logger=LogManager.getLogger(TutorialNinjaLogin.class);
    
    @Test(dataProvider = "testDataForValidLogin", dataProviderClass = DataProviderFromExcel.class)
    public void validLoginTest(String username, String password) {
        if (username==null||password==null||
                username.trim().isEmpty()||password.trim().isEmpty()) {
        	
        	logger.info("Empty data exists in excel");
            throw new SkipException("Skipping test due to empty Excel data");
        }

        try {
        	
            driver.get().findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]/a")).click();

            WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(20));

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']")));

            driver.get().findElement(By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']")).click();
            driver.get().findElement(By.id("input-email")).sendKeys(username);
            driver.get().findElement(By.id("input-password")).sendKeys(password);
            driver.get().findElement(By.xpath("//input[@value='Login']")).click();

            String expectedUrl = "https://tutorialsninja.com/demo/index.php?route=account/account";
            String actualUrl = driver.get().getCurrentUrl();

            Assert.assertEquals(actualUrl, expectedUrl);
            
            logger.info("Valid Login Test Succesfull");
        }
        catch(Exception e) {
        	Log.info(e.getMessage());
        }

    }

    @Test(dataProvider = "testDataForInvalidLogin", dataProviderClass = DataProviderFromExcel.class)
    public void invalidLoginTest(String username, String password) {
    	
        if (username==null||password==null||
                username.trim().isEmpty()||password.trim().isEmpty()) {
            throw new SkipException("Skipping test due to empty Excel data");
        }

        try {
        	 driver.get().findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]/a")).click();

             WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(20));
             wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']")));

             driver.get().findElement(By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']")).click();
             driver.get().findElement(By.id("input-email")).sendKeys(username);
             driver.get().findElement(By.id("input-password")).sendKeys(password);
             driver.get().findElement(By.xpath("//input[@value='Login']")).click();

             String text = driver.get().findElement(By.xpath("//div[contains(@class,'alert-danger')]")).getText();

             System.out.println(text);

             Assert.assertTrue(text.toLowerCase().contains("warning"));
             
             logger.info("Invalid Login Test Succesfull");
        }
        catch(Exception e) {
        	Log.info(e.getMessage());
        }
    }

    @Test(dataProvider = "testDataForValidSearch", dataProviderClass = DataProviderFromExcel.class)
    public void validSearchTest(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            throw new SkipException("Skipping test due to empty Excel data");
        }

        try {
            driver.get().findElement(By.name("search")).sendKeys(keyword, Keys.ENTER);

            Assert.assertTrue(driver.get().findElement(By.xpath("//*[@id=\"content\"]/div[2]/div[3]/div/label")).getText().equals("Sort By:"));
            
            logger.info("Valid Search Test Succesfull");
        }
        catch(Exception e) {
        	logger.info(e.getMessage());
        }

    }
    
    @Test(dataProvider = "testDataForInvalidSearch",dataProviderClass = DataProviderFromExcel.class)
    public void invalidSearchTest(String keyword) {

    	if (keyword==null||keyword.trim().isEmpty()) {
    		throw new SkipException("Skipping test due to empty Excel data");
    	}
    	
    	try {
    		driver.get().findElement(By.name("search")).sendKeys(keyword,Keys.ENTER);
        	
        	WebDriverWait wait=new WebDriverWait(driver.get(),Duration.ofSeconds(15));
        	
        	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"content\"]/p[2]")));
        	
        	Assert.assertTrue(driver.get().findElement(By.xpath("//*[@id=\"content\"]/p[2]")).getText().toLowerCase().contains("no product"));
        	
        	logger.info("Invalid Search Test Succesfull");
    	}
    	catch(Exception e) {
        	logger.error(e.getMessage());
        }
    	
    }
    

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        driver.set(new ChromeDriver());
        
        //setting driver for listener class
        ListenerForTutorialNinja.driver=driver.get();
        
        driver.get().manage().window().setSize(new Dimension(1920, 1080));
        driver.get().get("https://tutorialsninja.com/demo/");
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        if (driver.get()!=null) {
            driver.get().quit();
            driver.remove();
        }
    }
}