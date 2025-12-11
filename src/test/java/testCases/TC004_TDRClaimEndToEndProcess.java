package testCases;

import java.awt.AWTException;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.ClaimsPage;
import pageObjects.LoginPage;
import utilities.DataProviders;
import utilities.ExcelUtility;

public class TC004_TDRClaimEndToEndProcess 
{
	public WebDriver driver;
    public ExcelUtility excelUtil;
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
    @Test(dataProvider = "ClaimData", dataProviderClass = DataProviders.class, groups = {"ClaimFlow"},dependsOnGroups= {"EnrollmentFlow"})
    public void ClaimCreationAndApprovalFlow(String propName,String pmsId,String utName,String initiatorComments,String approverComments) throws InterruptedException, AWTException, IOException
    {
        

		String externalUsername = excelUtil.getCellValue(userCredentialsSheet, 3, 2);
		String externalPassword = excelUtil.getCellValue(userCredentialsSheet, 3, 3);
		String initiatorUsername = excelUtil.getCellValue(userCredentialsSheet, 1, 2);
		String initiatorPassword = excelUtil.getCellValue(userCredentialsSheet, 1, 3);
		
        //Step 1:External User & Claim Creation
		setupBrowser();
        login(externalUsername,externalPassword,true);
        ClaimsPage cpInitiator = new ClaimsPage(driver);
        System.out.println("Creating Claim for TDR Product");
        cpInitiator.claimCreation(propName, pmsId, utName,initiatorComments);
        System.out.println("Claim Created for TDR Product");
        tearDownBrowser();
        

        // Step 2️: External User & Enrollment Approval
        setupBrowser();
        login(initiatorUsername,initiatorPassword,false);
        ClaimsPage cpApprover = new ClaimsPage(driver);
        System.out.println("Approving Claim for TDR Product");
        cpApprover.claimApproval(utName,propName,approverComments);
        System.out.println("Claim Approved for TDR Product");
        tearDownBrowser();
    }

    public void setupBrowser() throws InterruptedException 
    {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    public void login(String username, String password,boolean isExternalUser) throws IOException, InterruptedException 
    {
        String externalSite = excelUtil.getCellValue(siteCredentialsSheet, 2, 3);
        String internalSite = excelUtil.getCellValue(siteCredentialsSheet, 1, 3);
        driver.get(externalSite);
        LoginPage lp = new LoginPage(driver);
        lp.sendUsername(username);
        lp.sendPassword(password);
        if(isExternalUser)
        {
        	//DO NOTHING
        }
        else
        {
        	lp.login(internalSite);
        }
    }

    public void tearDownBrowser() 
    {
        if (driver != null) 
        {
            driver.quit();
        }
    }
}
