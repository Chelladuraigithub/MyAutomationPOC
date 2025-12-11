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
import pageObjects.InvoicesPage;
import pageObjects.LoginPage;
import testBase.BaseClass;
import utilities.DataProviders;
import utilities.ExcelUtility;

public class TC005_TDRInvoiceEndToEndProcess 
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
    @Test(dataProvider = "InvoiceData", dataProviderClass = DataProviders.class, groups = {"InvoiceFlow"},dependsOnGroups= {"ClaimFlow"})
    public void InvoiceCreationAndApprovalFlow(String customerName,String propName,String searchKey,String amount,String invoiceDate,String initiatorComments,String approverComments) throws InterruptedException, AWTException, IOException
    {
       
		String externalUsername = excelUtil.getCellValue(userCredentialsSheet, 3, 2);
		String externalPassword = excelUtil.getCellValue(userCredentialsSheet, 3, 3);
		String initiatorUsername = excelUtil.getCellValue(userCredentialsSheet, 1, 2);
		String initiatorPassword = excelUtil.getCellValue(userCredentialsSheet, 1, 3);
		int invAmt = Integer.valueOf(amount);
		String invoiceAmount = BaseClass.invoiceAmountFormat(invAmt);
		
		
        //Step 1:Initiator Login & Invoice Creation
		setupBrowser();
        login(initiatorUsername,initiatorPassword,false);
        InvoicesPage ipInitiator = new InvoicesPage(driver);
        System.out.println("Creating Invoice for TDR Product");
        ipInitiator.invoiceCreation(customerName,propName,searchKey,amount,invoiceDate,initiatorComments);
        System.out.println("Claim Created for TDR Product");
        tearDownBrowser();
        
        
      //Step 2:External User Login & Invoice Approval
        setupBrowser();
        login(externalUsername,externalPassword,true);
        InvoicesPage ipApprover = new InvoicesPage(driver);
        System.out.println("Approving Invoice for TDR Product");
        ipApprover.invoiceApproval(amount,invoiceAmount,propName,approverComments);
        System.out.println("Invoice Approved for TDR Product");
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
