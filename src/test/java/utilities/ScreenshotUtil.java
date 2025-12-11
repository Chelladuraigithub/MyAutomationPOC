package utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class ScreenshotUtil
{
	public WebDriver driver;
	public static String captureScreenshot(WebDriver driver, String testName) 
	{
		 WebDriverManager.chromedriver().setup();
		 driver = new ChromeDriver();
	     File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	     String destPath = System.getProperty("user.dir") + "\\screenshots\\"+ testName + ".png";
	     File destFile = new File(destPath);
	     try 
	     {
	        Files.copy(srcFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
	     } 
	     catch (IOException e)
	     {
	         e.printStackTrace();
	     }
	        return destPath;
	}
}