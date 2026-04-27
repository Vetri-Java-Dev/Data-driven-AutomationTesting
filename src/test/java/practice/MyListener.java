package practice;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener{
	
	public void onTestSuccess(ITestResult result){
		try {
			screenShot();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void screenShot() throws FileNotFoundException {
		try {
			
			File src = ((TakesScreenshot) NewTest.getDriver()).getScreenshotAs(OutputType.FILE);

			File dest = new File("C:\\Users\\Vetrivel B\\OneDrive\\Desktop\\screenshot selenium\\tests.png");

			FileHandler.copy(src, dest);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
