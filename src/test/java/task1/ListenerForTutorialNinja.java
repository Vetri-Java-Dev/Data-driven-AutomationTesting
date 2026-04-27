package task1;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class ListenerForTutorialNinja implements ITestListener {
	
	static WebDriver driver;
	
	public void onTestFailure(ITestResult result) {
		System.out.print("Test Failed : "+result.getName());
		screenshot(result.getName());
	}
	
	public static void screenshot(String testName) {
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		File dest=new File("C:\\Users\\Vetrivel B\\OneDrive\\Desktop\\screenshot selenium\\"
				+testName+".png");
		
		try {
			FileUtils.copyFile(src, dest);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
