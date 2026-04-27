package practice;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.AfterMethod;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

@Listeners(MyListener.class)
public class NewTest {
	
	private static ThreadLocal<WebDriver> driver=new ThreadLocal<>();
	
  @Test
  public void searchIphone() {
	  
	  driver.get().findElement(By.xpath("//*[@id=\"search\"]/input")).sendKeys("Iphone",Keys.ENTER);
	  
	  WebDriverWait wait=new WebDriverWait(driver.get(),Duration.ofSeconds(15));
	  
	  wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='product-thumb']")));
	  List<WebElement> results=driver.get().findElements(By.xpath("//div[@class='product-thumb']"));
	  
	  System.out.print("No of products : "+results.size());
	  
	  System.out.print("Products : ");
	  for(WebElement element : results) {
		  System.out.println(element.getText());
	  }
	  
  }
  @BeforeMethod
  public void setUp() {
	  driver.set(new ChromeDriver());
	  driver.get().manage().window().maximize();
	  
	  driver.get().get("https://tutorialsninja.com/demo/");
  }

  @AfterMethod
  public void tearDown() {
	  driver.remove();
  }
  
  public static WebDriver getDriver() {
      return driver.get();
  }

}
