package com.testScripts;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

public class DemoBlazeLoginTestUsingExcelTestData {
	
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    //Logger
    public static Logger logger=LogManager.getLogger(DemoBlazeLoginTestUsingExcelTestData.class);
    
    @Test(dataProvider = "testDataForValid", dataProviderClass = DataProviderFromExcel.class)
    public void validLoginTest(String username,String password) {

        driver.get().findElement(By.id("login2")).click();

        WebDriverWait wait=new WebDriverWait(driver.get(), Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.id("loginusername")));
        
        driver.get().findElement(By.id("loginusername")).sendKeys(username);
        driver.get().findElement(By.id("loginpassword")).sendKeys(password);

        driver.get().findElement(By.xpath("//button[text()='Log in']")).click();
        
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.id("nameofuser")));
        
        Assert.assertTrue(driver.get().findElement(By.id("nameofuser")).getText().contains("Welcome"));
        
        System.out.print(driver.get().findElement(By.id("nameofuser")).getText());
        logger.info("Login succesfull");
        
    }

    @Test(dataProvider = "testDataForInvalid", dataProviderClass = DataProviderFromExcel.class)
    public void invalidPassword(String username, String password) {

        driver.get().findElement(By.id("login2")).click();

        WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
        
        driver.get().findElement(By.id("loginusername")).sendKeys(username);
        driver.get().findElement(By.id("loginpassword")).sendKeys(password);

        driver.get().findElement(By.xpath("//button[text()='Log in']")).click();

        wait.until(ExpectedConditions.alertIsPresent());

        Alert alert = driver.get().switchTo().alert();

        String message = alert.getText();
        System.out.println(message);

        alert.accept();

        Assert.assertTrue(message.contains("Wrong")||message.contains("User"),("Exception : "+message));
        
        logger.info("Message : "+message);
    }
    
    @BeforeMethod(alwaysRun=true)
    public void setup() {
    	driver.set(new ChromeDriver());
        driver.get().manage().window().maximize();
        driver.get().get("https://www.demoblaze.com/");
    }

    @AfterMethod(alwaysRun=true)
    public void teardown() {
        driver.get().quit();
    }
}