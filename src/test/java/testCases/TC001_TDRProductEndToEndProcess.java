package testCases;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.LoginPage;
import pageObjects.ProductPage;
import utilities.DataProviders;
import utilities.ExcelUtility;

public class TC001_TDRProductEndToEndProcess 
{

    public WebDriver driver;
    public ExcelUtility excelUtil;
    public ExtentReports extent;
    public ExtentTest test;

    String filepath = "C:\\Selenium Training\\SeleniumWebDriver\\AssurifiedAutomationPOC\\testData\\AssurifiedTestData.xlsx";
    String siteCredentialsSheet = "Site Credentials";
    String userCredentialsSheet = "User Credentials";

    @BeforeClass
    public void initExcelUtility() throws IOException 
    {
        excelUtil = new ExcelUtility(filepath);
        System.out.println("Excel Utility Initialized");
    }

    @AfterClass
    public void cleanUp() 
    {
        System.out.println("Execution Completed");
    }
    
    @Test(dataProvider = "ProductData", dataProviderClass = DataProviders.class, groups = {"ProductFlow"})
    public void productCreationAndApprovalFlow(String productType, String productName,String productVersion, String instruction, String snName,String comments,String appComments) throws InterruptedException, IOException 
    {
        String initiatorUsername = excelUtil.getCellValue(userCredentialsSheet, 1, 2);
		String initiatorPassword = excelUtil.getCellValue(userCredentialsSheet, 1, 3);
		String approverUsername = excelUtil.getCellValue(userCredentialsSheet, 2, 2);
		String approverPassword = excelUtil.getCellValue(userCredentialsSheet, 2, 3);
		
		// Step 1️: Initiator Login & Product Creation
        setupBrowser();
        login(initiatorUsername, initiatorPassword);
        ProductPage ppInitiator = new ProductPage(driver);
        System.out.println("Creating Product: " + productName);
        ppInitiator.productCreation(productType, productName, productVersion, instruction, snName,comments);
        System.out.println("Product Created: " + productName);
        tearDownBrowser();
        

        // Step 2️: Approver Login & Product Approval
        setupBrowser();
        login(approverUsername, approverPassword);
        ProductPage ppApprover = new ProductPage(driver);
        System.out.println("Approving Product: "+productName);
        ppApprover.productApprovalTDR(productName,appComments); // Ensure this method accepts productName
        System.out.println("Product Approved: " + productName);
        tearDownBrowser();

        System.out.println("-------------------------------------------------------------");
    }

    public void setupBrowser() 
    {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    public void login(String username, String password) throws IOException, InterruptedException 
    {
        String externalSite = excelUtil.getCellValue(siteCredentialsSheet, 2, 3);
        String internalSite = excelUtil.getCellValue(siteCredentialsSheet, 1, 3);
        driver.get(externalSite);
        LoginPage lp = new LoginPage(driver);
        lp.sendUsername(username);
        lp.sendPassword(password);
        lp.login(internalSite);
    }

    public void tearDownBrowser() 
    {
        if (driver != null) {
            driver.quit();
        }
    }
}
