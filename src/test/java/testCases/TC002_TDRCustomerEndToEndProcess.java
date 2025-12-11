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
import pageObjects.CustomerOnboardingPage;
import pageObjects.LoginPage;
import pageObjects.PolicyDeclarationPage;
import testBase.BaseClass;
import utilities.DataProviders;
import utilities.ExcelUtility;

public class TC002_TDRCustomerEndToEndProcess 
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
    
    @Test(dataProvider = "CustomerData", dataProviderClass = DataProviders.class, groups = {"CustomerFlow"},dependsOnGroups= {"ProductFlow"})
    public void CustomerCreationAndApprovalFlow(String product,String customerName,String daysForClaim,String daysForClaimSubmission,String daysForEnrollment,String propName,String preLimit,String liaLimit,String comments,String appComments,String externalComments) throws InterruptedException, AWTException, IOException 
    {
        String initiatorUsername = excelUtil.getCellValue(userCredentialsSheet, 1, 2);
		String initiatorPassword = excelUtil.getCellValue(userCredentialsSheet, 1, 3);
		String approverUsername = excelUtil.getCellValue(userCredentialsSheet, 2, 2);
		String approverPassword = excelUtil.getCellValue(userCredentialsSheet, 2, 3);
		String externalUsername = excelUtil.getCellValue(userCredentialsSheet, 3, 2);
		String externalPassword = excelUtil.getCellValue(userCredentialsSheet, 3, 3);
		
		
		//Get Policy Declaration Number using Random Method
        String policyDeclNo = BaseClass.getPolicyDeclarationNumber();
        
        // Step 1️: Initiator Login & Customer Creation
        setupBrowser(false);
        login(initiatorUsername, initiatorPassword,false);
        CustomerOnboardingPage cpInitiator = new CustomerOnboardingPage(driver);
        System.out.println("Creating Customer: " +customerName );
        cpInitiator.customerOnboardingCreation(product,customerName,daysForClaim,daysForClaimSubmission,daysForEnrollment,policyDeclNo,propName,preLimit,liaLimit,comments);
        System.out.println("Customer Created: " + customerName);
        tearDownBrowser();
		
		
        // Step 2️: Approver Login & Customer Approval
        setupBrowser(true);
        login(approverUsername, approverPassword,false);
        CustomerOnboardingPage cpApprover = new CustomerOnboardingPage(driver);
        System.out.println("Approving Customer: "+customerName);
        cpApprover.customerOnboardingApproval(product,customerName,appComments); // Ensure this method accepts productName
        System.out.println("Customer Approved: " + customerName);
        tearDownBrowser();

        System.out.println("-------------------------------------------------------------");
        
        // Step 3: External Login & Policy Approval
        setupBrowser(false);
        login(externalUsername, externalPassword,true);
        PolicyDeclarationPage pdApprover = new PolicyDeclarationPage(driver);
        System.out.println("Approving Policy Declaration Number: "+policyDeclNo);
        pdApprover.policyDeclarationApproval(policyDeclNo,externalComments,propName); // Ensure this method accepts Policy Declaration Number and External Comments
        System.out.println("Policy Approved: " + policyDeclNo);
        tearDownBrowser();

        System.out.println("-------------------------------------------------------------");
        
        
    }

    public void setupBrowser(boolean isCustomerApproval) throws InterruptedException 
    {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        if(isCustomerApproval)
        {
        	Thread.sleep(Duration.ofMinutes(1));
        }
        else
        {
        	//DO NOTHING
        }
    }

    public void login(String username, String password , boolean isPolicyApproval) throws IOException, InterruptedException 
    {
        String externalSite = excelUtil.getCellValue(siteCredentialsSheet, 2, 3);
        String internalSite = excelUtil.getCellValue(siteCredentialsSheet, 1, 3);
        driver.get(externalSite);
        LoginPage lp = new LoginPage(driver);
        lp.sendUsername(username);
        lp.sendPassword(password);
        if(isPolicyApproval)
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
        if (driver != null) {
            driver.quit();
        }
    }
}
