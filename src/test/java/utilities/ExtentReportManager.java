package utilities;

import org.testng.ITestListener;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class ExtentReportManager implements ITestListener
{

	private static ExtentReports extent;
    private static ExtentTest test;
    public static WebDriver driver;
	 
	    @Override
	    public void onStart(ITestContext context) 
	    {

	    	 String reportDirPath = System.getProperty("user.dir") + "/reports";
	    	 File reportDir = new File(reportDirPath);
	    	 if (!reportDir.exists()) 
	    	 {
	    	   reportDir.mkdirs(); // Create the reports folder
	    	 }
	    	 
	    	ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportDirPath + "/TestReport.html");
	        sparkReporter.config().setDocumentTitle("Automation Report");//Title of the report
			sparkReporter.config().setReportName("Functional Testing");//Name of the report
			sparkReporter.config().setTheme(Theme.DARK);//Theme of the report
	        extent = new ExtentReports();
	        extent.attachReporter(sparkReporter);
	        extent.setSystemInfo("Project Name", "Test Report");
	        extent.setSystemInfo("Computer Name","localhost");
			extent.setSystemInfo("Environment","QA");
			extent.setSystemInfo("Tester Name","Chelladurai");
			extent.setSystemInfo("OS","Windows 11");
			extent.setSystemInfo("Browser","Chrome");
	    }

	    @Override
	    public void onTestStart(ITestResult result) 
	    {
	    	System.out.println("Starting test: " + result.getMethod().getMethodName());
	    	test = extent.createTest(result.getMethod().getMethodName());
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) 
	    {
	    	test.pass("Test Passed");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) 
	    {
	    	if (test != null) 
	        {
	            test.fail(result.getThrowable());
	            
	            // Capture screenshot
	            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getMethod().getMethodName());

	            // Attach screenshot to report
	            if (screenshotPath != null) 
	            {
	                test.addScreenCaptureFromPath(screenshotPath);
	            } 
	            else 
	            {
	                System.err.println("Screenshot path is null for test: " + result.getMethod().getMethodName());
	            }
	        } 
	    	else 
	    	{
	            System.err.println("ExtentTest is null for test: " + result.getMethod().getMethodName());
	        }
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) 
	    {
	    	  test.skip("Test Skipped");
	     }

	    @Override
	    public void onFinish(ITestContext context) 
	    {
	    	extent.flush();

	    	String reportPath = System.getProperty("user.dir") + "/reports/TestReport.html";
	    	File reportFile = new File(reportPath);

	    	try 
	    	{
	    		if (reportFile.exists()) 
	    		{
	    			Desktop.getDesktop().browse(reportFile.toURI()); // Open in default browser
	    		} 
	    		else 
	    		{
	    			System.err.println("Report file not found at: " + reportPath);
	    		}
	    	} 
	    	catch (IOException e) 
	    	{
	    		e.printStackTrace();
	    	}

	    }
}