package testCases;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.EnrollmentPage;
import pageObjects.LoginPage;
import utilities.DataProviders;
import utilities.ExcelUtility;

public class TC003_TDREnrollmentEndToEndProcess 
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
    @Test(dataProvider = "EnrollmentData", dataProviderClass = DataProviders.class, groups = {"EnrollmentFlow"},dependsOnGroups= {"CustomerFlow"})
    public void EnrollmentCreationAndApprovalFlow(String propertyName,String customerName,String propertySearchKey,String unitSearchKey,String unitName,String rent,String pmsId,String unpaidRentAmount,String unpaidOtherAmount,String unpaidPostAmount,String recyAmount,String deposit,String comments) throws InterruptedException, IOException
    {
        String adminUsername = excelUtil.getCellValue(userCredentialsSheet, 4, 2);
		String adminPassword = excelUtil.getCellValue(userCredentialsSheet, 4, 3);
		String externalUsername = excelUtil.getCellValue(userCredentialsSheet, 3, 2);
		String externalPassword = excelUtil.getCellValue(userCredentialsSheet, 3, 3);
		
		
        //Step 1:Admin User & Enrollment Creation
		setupBrowser();
        login(adminUsername,adminPassword,true);
        EnrollmentPage epInitiator = new EnrollmentPage(driver);
        System.out.println("Creating Enrollment for TDR Product");
        epInitiator.enrollmentCreation(propertyName,customerName,propertySearchKey, unitSearchKey, unitName, rent, pmsId, unpaidRentAmount, unpaidOtherAmount, unpaidPostAmount, recyAmount, deposit);
        System.out.println("Enrollment Created for TDR Product");
        tearDownBrowser();
		
		
        // Step 2️: External User & Enrollment Approval
        setupBrowser();
        login(externalUsername,externalPassword,true);
        EnrollmentPage epApprover = new EnrollmentPage(driver);
        System.out.println("Approving Enrollment for TDR Product");
        epApprover.enrollmentApproval(unitName,comments,propertyName); // Ensure this method accepts Unit Name ,property name , and comments
        System.out.println("Enrollment Approved for TDR Product");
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

    public void login(String username, String password,boolean isAdminOrExternalUser) throws IOException, InterruptedException 
    {
        String externalSite = excelUtil.getCellValue(siteCredentialsSheet, 2, 3);
        String internalSite = excelUtil.getCellValue(siteCredentialsSheet, 1, 3);
        driver.get(externalSite);
        LoginPage lp = new LoginPage(driver);
        lp.sendUsername(username);
        lp.sendPassword(password);
        if(isAdminOrExternalUser)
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
