package testBase;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.BasePage;
import pageObjects.LoginPage;
import utilities.ExcelUtility;

	public class BaseClass extends BasePage
	{
		public BaseClass(WebDriver driver) 
		{
			super(driver);
		}
		static WebDriver driver;
		static LocalDate today = LocalDate.now();
		
		//Invoice Date
		static LocalDate invoiceDate = today.plusDays(60);
		
		//MPA Details
		static LocalDate signatureDate = today.minusDays(30);
		static LocalDate effectiveDate = today.minusDays(10);
		static LocalDate nonRenewalDate = today.plusDays(15);
		static LocalDate expirationDate = today.plusDays(360);
		
		//Policy Date Details
		static LocalDate polIssueDate = today.minusDays(95);
		static LocalDate polStartDate = today.minusDays(90);
		static LocalDate polEffectiveDate = today.plusDays(10);
		static LocalDate polEndDate = today.plusDays(30);
		
		//Lease Date Details
		static LocalDate leaseStDate = today.minusDays(85);
		static LocalDate leaseEdDate = today.plusDays(230);
		static LocalDate leaseMinDate = today.minusDays(75);
		static LocalDate leaseMoutDate = today.minusDays(45);
		
		private static HashMap<String,String> dataMap = new HashMap<>();
		public static void setData(String key , String value)
		{
			dataMap.put(key, value);
		}
		public static String getData(String key)
		{
			return dataMap.get(key);
		}
		public static String getCapitalize(String month)
		{
			 String firstLetter = month.substring(0, 1);
			 //Change remaining letter to lowercase
			 String remainingLetters = month.substring(1, month.length()).toLowerCase();

			 // change the first letter to uppercase
			    firstLetter = firstLetter.toUpperCase();

			 // join the two substrings
			 month = firstLetter + remainingLetters;
			 
			 return month;
		}
		
		public static String getCurrentMonth()
		{
			String curMonth = today.getMonth().name();
			String currentMonth = BaseClass.getCapitalize(curMonth);
			return currentMonth;
		}
		
		public static String getCurrentYear()
		{
			int curYear = today.getYear();
			String currentYear = Integer.toString(curYear);
			return currentYear;
		}
		
		public static String getInvoiceDate()
		{
		    String invoiceMonth = Integer.toString(invoiceDate.getMonthValue());
		    String invoiceYear = Integer.toString(invoiceDate.getYear());
		    String invoiceDate = invoiceMonth + "-"+invoiceYear;
		    return invoiceDate;
		}
		
		public static String invoiceAmountFormat(int amount)
		{
			 int amt = amount;
		     String amountFormat = String.format("%,d", amt);
			 String invoiceAmount = "$"+amountFormat+".00";
			 return invoiceAmount;
		}
		
		public static void documentUpload() throws InterruptedException, AWTException
		{
			StringSelection filePath = new StringSelection("C:\\Users\\u473608\\Downloads\\dummy.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePath, null);
			Thread.sleep(5000);
			Robot robot = new Robot();
			robot.delay(500);
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.delay(500);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyPress(KeyEvent.VK_ENTER);
		}
		
		// MPA Date Logics Method
		public static String getSignatureMonth()
		{
			String signMonth = signatureDate.getMonth().name();
			String signatureMonth = BaseClass.getCapitalize(signMonth);
			return signatureMonth;
		}
		
		public static String getEffectiveMonth()
		{
			String effMonth = effectiveDate.getMonth().name();
			String effectiveMonth = BaseClass.getCapitalize(effMonth);
			return effectiveMonth;
		}
		public static String getNonRenewalMonth()
		{
			String nonRenMonth = nonRenewalDate.getMonth().name();
			String nonRenewableMonth = BaseClass.getCapitalize(nonRenMonth);
			return nonRenewableMonth;
		}
		public static String getExpirationMonth()
		{
			String expMonth = expirationDate.getMonth().name();
			String expirationMonth = BaseClass.getCapitalize(expMonth);
			return expirationMonth;
		}
		public static String getSignatureDate()
		{
			int signDate = signatureDate.getDayOfMonth();
			String signatureDate = Integer.toString(signDate);
			return signatureDate;
		}
		public static String getEffectiveDate()
		{
			int effDate = effectiveDate.getDayOfMonth();  
			String effectiveDate = Integer.toString(effDate);
			return effectiveDate;
		}
		public static String getNonRenewableDate()
		{
			int nonRenDate = nonRenewalDate.getDayOfMonth();  
			String nonRenewalDate = Integer.toString(nonRenDate);
			return nonRenewalDate;
		}
		public static String getExpirationDate()
		{
			int expDate = expirationDate.getDayOfMonth();  
			String expirationDate = Integer.toString(expDate);
			return expirationDate;
		}
		public static String getExpirationYear()
		{
			int expYear = expirationDate.getYear();
			String expirationYear = Integer.toString(expYear);
			return expirationYear;
		}
		// --> Policy Date Logics Method
		
		public static String getPolicyIssueMonth()
		{
			String polIssueMonth = polIssueDate.getMonth().name();
			String policyIssueMonth = BaseClass.getCapitalize(polIssueMonth);
			return policyIssueMonth;
		}
		public static String getPolicyStartMonth()
		{
			String polStMonth = polStartDate.getMonth().name();
			String policyStartMonth = BaseClass.getCapitalize(polStMonth);
			return policyStartMonth;
		}
		public static String getPolicyEffectiveMonth()
		{
			String polEffMonth = polEffectiveDate.getMonth().name();
			String policyEffectiveMonth = BaseClass.getCapitalize(polEffMonth);
			return policyEffectiveMonth;
		}
		public static String getPolicyEndMonth()
		{
			String polEdMonth = polEndDate.getMonth().name();
			String policyEndMonth = BaseClass.getCapitalize(polEdMonth);
			return policyEndMonth;
		}
		public static String getPolicyIssueDate()
		{
			int policyIssDate = polIssueDate.getDayOfMonth();  
			String policyIssueDate = Integer.toString(policyIssDate);
			return policyIssueDate;
		}
		public static String getPolicyStartDate()
		{
			int policyStDate = polStartDate.getDayOfMonth();  
			String policyStartDate = Integer.toString(policyStDate);
			return policyStartDate;
		}
		public static String getPolicyEffectiveDate()
		{
			int policyEffDate = polEffectiveDate.getDayOfMonth();  
			String policyEffectiveDate = Integer.toString(policyEffDate);
			return policyEffectiveDate;
		}
		public static String getPolicyEndDate()
		{
			int policyEdDate = polEndDate.getDayOfMonth();  
			String policyEndDate = Integer.toString(policyEdDate);
			return policyEndDate;
		}
		
		
		// --> Lease Date Logics Method
		
		public static String getLeaseStartMonth()
		{
			String leaseStMonth = leaseStDate.getMonth().name();
			String leaseStartMonth = BaseClass.getCapitalize(leaseStMonth);
			return leaseStartMonth;
		}
		public static String getLeaseEndMonth()
		{
			String leaseEdMonth = leaseEdDate.getMonth().name();
			String leaseEndMonth = BaseClass.getCapitalize(leaseEdMonth);
			return leaseEndMonth;
		}
		public static String getLeaseMoveInMonth()
		{
			String moveInMonth = leaseMinDate.getMonth().name();
			String leaseMoveInMonth = BaseClass.getCapitalize(moveInMonth);
			return leaseMoveInMonth;
		}
		public static String getLeaseMoveOutMonth()
		{
			String moveOutMonth = leaseMoutDate.getMonth().name();
			String leaseMoveOutMonth = BaseClass.getCapitalize(moveOutMonth);
			return leaseMoveOutMonth;
		}
				
		public static String getLeaseStartDate()
		{
			int leaStDate = leaseStDate.getDayOfMonth();  
			String leaseStartDate = Integer.toString(leaStDate);
			return leaseStartDate;
		}
		public static String getLeaseEndDate()
		{
			int leaEdDate = leaseEdDate.getDayOfMonth();  
			String leaseEndDate = Integer.toString(leaEdDate);
			return leaseEndDate;
		}
		public static String getMoveInDate()
		{
			int movInDate = leaseMinDate.getDayOfMonth();  
			String moveInDate = Integer.toString(movInDate);
			return moveInDate;
		}
		public static String getMoveOutDate()
		{
			int movOutDate = leaseMoutDate.getDayOfMonth();  
			String moveOutDate = Integer.toString(movOutDate);
			return moveOutDate;
		}
		public static String getLeaseEndYear()
		{
			int leaseEdYear = leaseEdDate.getYear();
			String leaseEndYear = Integer.toString(leaseEdYear);
			return leaseEndYear;
		}
		public static String getPolicyDeclarationNumber()
		{
			Random rand = new Random();
			int number = 100000 + rand.nextInt(900000); // ensures a 6-digit number
			String pdnCode = "PDN" + number;
			return pdnCode;

		}
		
		public static void holdAndReleaseProduct(String productName,String txtRelease,WebDriver driver,boolean isApprover) throws InterruptedException
		{
			Thread.sleep(2000);
			WebDriverWait btnHold = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnHold.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Hold']"))).click();
			
			Thread.sleep(9000);
			
			WebDriverWait gridIcon = new WebDriverWait(driver, Duration.ofSeconds(30));
			gridIcon.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[@class='IconWidget---medium IconWidget---inDarkBackground']//*)[1]/parent::span"))).click();
			
			Thread.sleep(5000);
			
			WebElement element = driver.findElement(By.xpath("//strong[text()='Products']/preceding::strong[text()='Work In Progress']"));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

			WebDriverWait searchProduct = new WebDriverWait(driver, Duration.ofSeconds(30));
			searchProduct.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Search---']"))).sendKeys(productName);
			
			Thread.sleep(5000);
			
			WebDriverWait btnSearch = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnSearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Search']"))).click();
			
			WebDriverWait viewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
			viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(text(),'"+productName+"')]"))).click();
			
			if(isApprover)
			{
				WebDriverWait comments = new WebDriverWait(driver, Duration.ofSeconds(30));
				comments.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/following::textarea"))).clear();
				
				WebDriverWait commentsRelease = new WebDriverWait(driver, Duration.ofSeconds(30));
				commentsRelease.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/following::textarea"))).sendKeys(txtRelease);
				
			}
			else
			{
			WebDriverWait comments = new WebDriverWait(driver, Duration.ofSeconds(30));
			comments.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='FieldLayout---input_below']/div[contains(@class,'ParagraphWidget---container')]/following::textarea"))).clear();
			
			WebDriverWait commentsRelease = new WebDriverWait(driver, Duration.ofSeconds(30));
			commentsRelease.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='FieldLayout---input_below']/div[contains(@class,'ParagraphWidget---container')]/following::textarea"))).sendKeys(txtRelease);
			}
			
			Thread.sleep(4000);
			
			WebDriverWait btnRelease = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnRelease.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Release']"))).click();
			
			Thread.sleep(9000);
			
			WebDriverWait clearProductSearch = new WebDriverWait(driver, Duration.ofSeconds(30));
			clearProductSearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Search---']"))).clear();
				
			WebDriverWait gridIconClick = new WebDriverWait(driver, Duration.ofSeconds(30));
			gridIconClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[@class='IconWidget---medium IconWidget---inDarkBackground']//*)[1]/parent::span"))).click();
			
			Thread.sleep(3000);
			
			WebDriverWait productsDashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
			productsDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Products']"))).click();
			
			WebDriverWait clearProductSearchTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
			clearProductSearchTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Search Product---']"))).clear();
			
			WebDriverWait searchProductTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
			searchProductTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Search Product---']"))).sendKeys(productName);
			
			WebDriverWait btnSearchTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnSearchTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Search']"))).click();
			
			WebDriverWait viewLinkTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
			viewLinkTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='"+productName+"']/ancestor::td/preceding-sibling::td//a[text()='View']"))).click();
			
			if(isApprover)
			{
				WebDriverWait commentsClick = new WebDriverWait(driver, Duration.ofSeconds(30));
				commentsClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/following::textarea"))).click();
				
				Thread.sleep(2000);
			}
		}
		
		public static void rejectAndResubmitProduct(String productName,String txtResubmit,WebDriver driver) throws InterruptedException, IOException
		{
			String filepath = "C:\\Selenium Training\\SeleniumWebDriver\\AssurifiedAutomationPOC\\testData\\AssurifiedTestData.xlsx";
			String userCredentialsSheet = "User Credentials";
			String siteCredentialsSheet = "Site Credentials";
			
			//Get Data From Excel
			ExcelUtility utility = new ExcelUtility(filepath);
			String internalSite = utility.getCellValue(siteCredentialsSheet, 1, 3);
			String externalSite = utility.getCellValue(siteCredentialsSheet, 2, 3);
			String initiatorUsername = utility.getCellValue(userCredentialsSheet, 1, 2);
			String initiatorPassword = utility.getCellValue(userCredentialsSheet, 1, 3);
			/*
			String approverUsername = utility.getCellValue(userCredentialsSheet, 2, 2);
			String approverPassword = utility.getCellValue(userCredentialsSheet, 2, 3);
			*/
			
			WebDriverWait btnReject = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnReject.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Reject']"))).click();
			Thread.sleep(3000);
			
			//Approver Window
			String windowHandle = driver.getWindowHandle();
			
			//Login as Internal Initiator
			ChromeOptions options = new ChromeOptions();
			options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
			options.setExperimentalOption("useAutomationExtension", false);
			
			WebDriverManager.chromedriver().setup();
			WebDriver driverTwo = new ChromeDriver(options);
			
			driverTwo.get(externalSite);
			driverTwo.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driverTwo.manage().window().maximize();
			
			String targetWindow = driverTwo.getWindowHandle();
			driverTwo.switchTo().window(targetWindow);
			
			LoginPage lp = new LoginPage(driverTwo);
			lp.sendUsername(initiatorUsername);
			lp.sendPassword(initiatorPassword);
			lp.login(internalSite);
		
			Thread.sleep(3000);
			WebDriverWait productsDashboard = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			productsDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Products']"))).click();
			
			WebDriverWait searchProduct = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			searchProduct.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Search Product---']"))).sendKeys(productName);
			
			WebDriverWait btnSearch = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnSearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Search']"))).click();
			
			WebDriverWait viewLink = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='"+productName+"']/ancestor::td/preceding-sibling::td//a[text()='View']"))).click();
			
			WebDriverWait comments = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			comments.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Comments']/following::textarea"))).sendKeys(txtResubmit);
				
			WebDriverWait btnNext = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnNext.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Next']"))).click();
			
			WebDriverWait btnNextFirstClick = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnNextFirstClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Next']"))).click();
			
			WebDriverWait btnNextSecondClick = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnNextSecondClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Next']"))).click();
			
			WebDriverWait btnNextThirdClick = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnNextThirdClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Next']"))).click();
			
			WebDriverWait btnResubmit = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnResubmit.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Resubmit']"))).click();
			
			Thread.sleep(2000);
			//Close the second chrome browser
			driverTwo.quit();
			
			//Close the first chrome browser
			driver.switchTo().window(windowHandle);
			
			Thread.sleep(3000);
			
			WebDriverWait btnRefresh = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnRefresh.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Manage filters']/following::button"))).click();
			
			Thread.sleep(10000);
			
			WebDriverWait viewLinkTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
			viewLinkTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='"+productName+"']/ancestor::td/preceding-sibling::td//a[text()='View']"))).click();
			/*
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver(options);
			
			driver.get(externalSite);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().window().maximize();
			
			String targetWindowTwo = driver.getWindowHandle();
			driver.switchTo().window(targetWindowTwo);
			
			LoginPage lpTwo = new LoginPage(driver);
			lpTwo.sendUsername(approverUsername);
			lpTwo.sendPassword(approverPassword);
			lpTwo.login(internalSite);
			
			ProductPage pp = new ProductPage(driver);
			pp.productApprovalTDR(productName,"");
			*/
		}
		public static void holdAndReleaseCustomer(String customerName,String productName,String txtRelease,WebDriver driver,boolean isApprover) throws InterruptedException, AWTException
		{
			Thread.sleep(3000);
			
			WebDriverWait btnHold = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnHold.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Hold']"))).click();
			
			if(isApprover)
			{
				Thread.sleep(5000);
				WebDriverWait btnClose = new WebDriverWait(driver, Duration.ofSeconds(30));
				btnClose.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='RecordActionModalWidget---modal_close_control']"))).click();
			}
			
			Thread.sleep(9000);
			/*
			WebElement element = driver.findElement(By.xpath("(//span[@class='IconWidget---medium IconWidget---inDarkBackground']//*)[1]/parent::span"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
			element.click();
			*/
			WebDriverWait gridIcon = new WebDriverWait(driver, Duration.ofSeconds(30));
			gridIcon.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[@class='IconWidget---medium IconWidget---inDarkBackground']//*)[1]/parent::span"))).click();
		
			WebDriverWait dashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
			dashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Products']/preceding::strong[text()='Work In Progress']"))).click();
				
			WebDriverWait searchProduct = new WebDriverWait(driver, Duration.ofSeconds(30));
			searchProduct.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Search---']"))).sendKeys(customerName);
			
			WebDriverWait btnSearch = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnSearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Search']"))).click();
			
			Thread.sleep(10000);
			
			WebDriverWait btnRefresh = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnRefresh.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Manage filters']/following::button"))).click();
										
			WebDriverWait viewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
			viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(text(),'"+customerName+"')]"))).click();
			
			WebDriverWait comments = new WebDriverWait(driver, Duration.ofSeconds(30));
			comments.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/parent::div/following-sibling::div//textarea"))).clear();
			
			WebDriverWait commentsRelease = new WebDriverWait(driver, Duration.ofSeconds(30));
			commentsRelease.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/parent::div/following-sibling::div//textarea"))).sendKeys(txtRelease);
			
			Thread.sleep(2000);
			
			WebDriverWait btnRelease = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnRelease.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Release']"))).click();
			
			Thread.sleep(5000);
			
			WebDriverWait clearCustomerSearchTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
			clearCustomerSearchTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Search---']"))).clear();
			
			WebDriverWait gridIconClick = new WebDriverWait(driver, Duration.ofSeconds(30));
			gridIconClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[@class='IconWidget---medium IconWidget---inDarkBackground']//*)[1]/parent::span"))).click();
				
			Thread.sleep(3000);
				
			WebDriverWait customersDashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
			customersDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Customers']"))).click();
				
			if(isApprover)
			{
				WebDriverWait clearCustomerSearch = new WebDriverWait(driver, Duration.ofSeconds(30));
				clearCustomerSearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Search Customer---']"))).clear();
				
				WebDriverWait searchCustomer = new WebDriverWait(driver, Duration.ofSeconds(30));
				searchCustomer.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Search Customer---']"))).sendKeys(customerName);
			}
			else
			{
			WebDriverWait searchCustomer = new WebDriverWait(driver, Duration.ofSeconds(30));
			searchCustomer.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Search Customer---']"))).sendKeys(customerName);
			}
			
			WebDriverWait btnSearchOne = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnSearchOne.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Search']"))).click();
			Thread.sleep(3000);
				
			WebDriverWait viewLinkCustomer = new WebDriverWait(driver, Duration.ofSeconds(30));
			viewLinkCustomer.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/div/p[text()='"+customerName+"']/preceding::td/div/p/a[text()='View']"))).click();
				
			WebDriverWait lastPage = new WebDriverWait(driver, Duration.ofSeconds(30));
			lastPage.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@aria-label='Last page']"))).click();
				
			WebDriverWait lastPageViewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
			lastPageViewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/div/p[text()='"+productName+"']/ancestor::td/preceding-sibling::td/div/p/ancestor::td/preceding-sibling::td/div/p/a[text()='View']"))).click();
			
			if(isApprover)
			{
				WebDriverWait commField = new WebDriverWait(driver, Duration.ofSeconds(30));
				commField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/parent::div/following-sibling::div//textarea"))).click();
				
				Thread.sleep(5000);
			}
			else
			{
				
			WebDriverWait commentsClear = new WebDriverWait(driver, Duration.ofSeconds(30));
			commentsClear.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/parent::div/following-sibling::div//textarea"))).clear();
			
			WebDriverWait commentsClick = new WebDriverWait(driver, Duration.ofSeconds(30));
			commentsClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/parent::div/following-sibling::div//textarea"))).clear();
			
			Thread.sleep(4000);
			
			}
			
		}
		
		public static void rejectAndResubmitCustomer(String customerName,String productName,String txtResubmit,WebDriver driver) throws InterruptedException, IOException
		{
			String filepath = "C:\\Selenium Training\\SeleniumWebDriver\\AssurifiedAutomationPOC\\testData\\AssurifiedTestData.xlsx";
			String userCredentialsSheet = "User Credentials";
			String siteCredentialsSheet = "Site Credentials";
			
			//Get Data From Excel
			ExcelUtility utility = new ExcelUtility(filepath);
			String internalSite = utility.getCellValue(siteCredentialsSheet, 1, 3);
			String externalSite = utility.getCellValue(siteCredentialsSheet, 2, 3);
			String initiatorUsername = utility.getCellValue(userCredentialsSheet, 1, 2);
			String initiatorPassword = utility.getCellValue(userCredentialsSheet, 1, 3);
			/*
			String approverUsername = utility.getCellValue(userCredentialsSheet, 2, 2);
			String approverPassword = utility.getCellValue(userCredentialsSheet, 2, 3);
			*/
			
			Thread.sleep(3000);
			
			WebDriverWait btnReject = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnReject.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Reject']"))).click();
			Thread.sleep(3000);
			
			//Approver Window
			String windowHandle = driver.getWindowHandle();
			
			//Login as Internal Initiator
			ChromeOptions options = new ChromeOptions();
			options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
			options.setExperimentalOption("useAutomationExtension", false);
			
			WebDriverManager.chromedriver().setup();
			WebDriver driverTwo = new ChromeDriver(options);
			
			driverTwo.get(externalSite);
			driverTwo.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driverTwo.manage().window().maximize();
			
			String targetWindow = driverTwo.getWindowHandle();
			driverTwo.switchTo().window(targetWindow);
			
			LoginPage lp = new LoginPage(driverTwo);
			lp.sendUsername(initiatorUsername);
			lp.sendPassword(initiatorPassword);
			lp.login(internalSite);
		
			Thread.sleep(3000);
			
			WebDriverWait customersDashboard = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			customersDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Customers']"))).click();
			
			WebDriverWait searchCustomer = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			searchCustomer.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Search Customer---']"))).sendKeys(customerName);
			
			WebDriverWait btnSearchOne = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnSearchOne.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Search']"))).click();
			Thread.sleep(3000);
			
			WebDriverWait viewLinkCustomer = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			viewLinkCustomer.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/div/p[text()='"+customerName+"']/preceding::td/div/p/a[text()='View']"))).click();
			
			WebDriverWait lastPage = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			lastPage.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@aria-label='Last page']"))).click();
			
			WebDriverWait lastPageViewLink = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			lastPageViewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/div/p[text()='"+productName+"']/ancestor::td/preceding-sibling::td/div/p/ancestor::td/preceding-sibling::td/div/p/a[text()='View']"))).click();
				
			WebDriverWait btnNext = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnNext.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Next']"))).click();
			
			WebDriverWait btnNextFirstClick = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnNextFirstClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Next']"))).click();
			
			WebDriverWait btnNextSecondClick = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnNextSecondClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Next']"))).click();
			
			WebDriverWait checklistOne = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			checklistOne.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Customer Onboarding Checklist Complete']"))).click();
			
			WebDriverWait checklistTwo = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			checklistTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Customer Intake Form Complete']"))).click();
			
			WebDriverWait checklistThree = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			checklistThree.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='UAT Complete']"))).click();
			Thread.sleep(5000);
			
			WebDriverWait btnPreview = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnPreview.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Preview']"))).click();
			
			WebDriverWait commField = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			commField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/parent::div/following-sibling::div//textarea"))).sendKeys(txtResubmit);
			
			Thread.sleep(3000);
			
			WebDriverWait btnResubmit = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnResubmit.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Resubmit']"))).click();
			
			//Close the second chrome browser
			driverTwo.quit();
			
			//Close the first chrome browser
			driver.switchTo().window(windowHandle);
			
			Thread.sleep(5000);
			
			WebDriverWait btnRefresh = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnRefresh.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()=' View All']/following::strong[text()=' Refresh']"))).click();
			
			//Scroll down to the bottom of the page
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,1000)");

			Thread.sleep(Duration.ofMinutes(1));
			
			WebDriverWait lastPageLink = new WebDriverWait(driver, Duration.ofSeconds(30));
			lastPageLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@aria-label='Last page']"))).click();
			
			WebDriverWait customerViewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
			customerViewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/div/p[text()='"+productName+"']/ancestor::td/preceding-sibling::td/div/p/ancestor::td/preceding-sibling::td/div/p/a[text()='View']"))).click();
		}
		
		public static void holdAndReleasePolicyDeclaration(String policyNumber,String txtRelease,WebDriver driver,String propertyName) throws InterruptedException
		{
			WebDriverWait btnHold = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnHold.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Hold']"))).click();
			
			WebDriverWait clearPolicyNumberSearch = new WebDriverWait(driver,Duration.ofSeconds(30));
			clearPolicyNumberSearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Policy Declaration Number---']"))).clear();
			
			Thread.sleep(9000);
			
			WebDriverWait gridIcon = new WebDriverWait(driver, Duration.ofSeconds(30));
			gridIcon.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='app']/div[@class='top-nav']/i"))).click();
			
			Thread.sleep(5000);
			
			WebElement element = driver.findElement(By.xpath("//div[text()='Work in Progress']"));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

			WebDriverWait searchPropertyName = new WebDriverWait(driver, Duration.ofSeconds(30));
			searchPropertyName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Search---']"))).sendKeys(propertyName);
			
			WebDriverWait btnSearch = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnSearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Entity']/preceding::span[text()='Search']"))).click();
			
			Thread.sleep(8000);
			
			WebDriverWait btnRefresh = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnRefresh.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'Button---btn_wrapper Button---default_direction Button---in_align_end Button---inSideBySide Button---pointer_events tether-target tether-o')]/following-sibling::div//button"))).click();
			
			WebDriverWait viewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
			viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='Policy Declarations']/ancestor::td/preceding::a[contains(text(),'"+propertyName+"')]"))).click();
			
			WebDriverWait comments = new WebDriverWait(driver, Duration.ofSeconds(30));
			comments.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Comments']/following::textarea"))).clear();
			
			WebDriverWait commentsRelease = new WebDriverWait(driver, Duration.ofSeconds(30));
			commentsRelease.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Comments']/following::textarea"))).sendKeys(txtRelease);
			
			Thread.sleep(2000);
			
			WebDriverWait btnRelease = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnRelease.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Release']"))).click();
			
			Thread.sleep(9000);
			
			WebDriverWait clearPolicySearch = new WebDriverWait(driver, Duration.ofSeconds(30));
			clearPolicySearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Search---']"))).clear();
				
			WebDriverWait gridIconClick = new WebDriverWait(driver, Duration.ofSeconds(30));
			gridIconClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='app']/div[@class='top-nav']/i"))).click();
			
			Thread.sleep(3000);
			
			WebDriverWait policyDeclarationsDashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
			policyDeclarationsDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Policy Declarations']"))).click();
			
			Thread.sleep(8000);
			
			WebDriverWait policyNumberSearch = new WebDriverWait(driver,Duration.ofSeconds(30));
			policyNumberSearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Policy Declaration Number---']"))).sendKeys(policyNumber);
			Thread.sleep(2000);
			
			WebDriverWait btnSearchTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnSearchTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Policy Declaration Number---']/parent::div/parent::div/parent::div/parent::div/parent::div/following-sibling::div//button"))).click();
			
			Thread.sleep(5000);
			
			WebDriverWait viewLinkOne = new WebDriverWait(driver, Duration.ofSeconds(30));
			viewLinkOne.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/div/p[text()='"+policyNumber+"']/ancestor::td/preceding-sibling::td/div/div/span/parent::div/ancestor::td/preceding-sibling::td/div/p/a[text()='View']"))).click();
		}
		public static void rejectAndResubmitPolicyDeclaration(String policyNumber,String txtResubmit,WebDriver driver) throws InterruptedException, IOException
		{
			String filepath = "C:\\Selenium Training\\SeleniumWebDriver\\AssurifiedAutomationPOC\\testData\\AssurifiedTestData.xlsx";
			String userCredentialsSheet = "User Credentials";
			String siteCredentialsSheet = "Site Credentials";
			
			//Get Data From Excel
			ExcelUtility utility = new ExcelUtility(filepath);
			String internalSite = utility.getCellValue(siteCredentialsSheet, 1, 3);
			String externalSite = utility.getCellValue(siteCredentialsSheet, 2, 3);
			String initiatorUsername = utility.getCellValue(userCredentialsSheet, 1, 2);
			String initiatorPassword = utility.getCellValue(userCredentialsSheet, 1, 3);
			
			Thread.sleep(3000);
			
			WebDriverWait btnReject = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnReject.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Reject']"))).click();
			
			Thread.sleep(5000);
			
			WebDriverWait clearPolicyNumberSearch = new WebDriverWait(driver,Duration.ofSeconds(30));
			clearPolicyNumberSearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Policy Declaration Number---']"))).clear();
			
			
			//Approver Window
			String windowHandle = driver.getWindowHandle();
			
			//Login as Internal Initiator
			ChromeOptions options = new ChromeOptions();
			options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
			options.setExperimentalOption("useAutomationExtension", false);
			
			WebDriverManager.chromedriver().setup();
			WebDriver driverTwo = new ChromeDriver(options);
			
			driverTwo.get(externalSite);
			driverTwo.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driverTwo.manage().window().maximize();
			
			String targetWindow = driverTwo.getWindowHandle();
			driverTwo.switchTo().window(targetWindow);
			
			LoginPage lp = new LoginPage(driverTwo);
			lp.sendUsername(initiatorUsername);
			lp.sendPassword(initiatorPassword);
			lp.login(internalSite);
		
			Thread.sleep(3000);
			
			WebDriverWait policyDeclarationsDashboard = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			policyDeclarationsDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Policy Declarations']"))).click();
			
			WebDriverWait policyNumberSearch = new WebDriverWait(driverTwo,Duration.ofSeconds(30));
			policyNumberSearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Policy Declaration Number---']"))).sendKeys(policyNumber);
			Thread.sleep(2000);
			
			WebDriverWait btnSearchTwo = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnSearchTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Policy Declaration Number---']/parent::div/parent::div/parent::div/parent::div/parent::div/following-sibling::div//button"))).click();
			
			Thread.sleep(5000);
			
			WebDriverWait viewLinkOne = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			viewLinkOne.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/div/p[text()='"+policyNumber+"']/ancestor::td/preceding-sibling::td/div/div/span/parent::div/ancestor::td/preceding-sibling::td/div/p/a[text()='View']"))).click();
			
			WebDriverWait commField = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			commField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/parent::div/following-sibling::div//textarea"))).sendKeys(txtResubmit);
			
			Thread.sleep(4000);
			
			WebDriverWait btnResubmit = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnResubmit.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Resubmit']"))).click();
			
			Thread.sleep(2000);
			//Close the second chrome browser
			driverTwo.quit();
			
			//Close the first chrome browser
			driver.switchTo().window(windowHandle);
			
			Thread.sleep(3000);
			
			WebDriverWait policyNumberSearchTwo = new WebDriverWait(driver,Duration.ofSeconds(30));
			policyNumberSearchTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Policy Declaration Number---']"))).sendKeys(policyNumber);
			Thread.sleep(2000);
			
			WebDriverWait btnSearchThree = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnSearchThree.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Policy Declaration Number---']/parent::div/parent::div/parent::div/parent::div/parent::div/following-sibling::div//button"))).click();
			Thread.sleep(4000);
			
			WebDriverWait btnRefresh = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnRefresh.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'Button---btn_wrapper Button---default_direction appian-context-last-in-list Button---in_align_end Button---inSideBySide Button---pointer_events ')]/button"))).click();
			Thread.sleep(5000);
			
			WebDriverWait viewLinkTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
			viewLinkTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/div/p[text()='"+policyNumber+"']/ancestor::td/preceding-sibling::td/div/div/span/parent::div/ancestor::td/preceding-sibling::td/div/p/a[text()='View']"))).click();
		}
		public static void holdAndReleaseEnrollment(String unitName,String txtRelease,WebDriver driver) throws InterruptedException
		{
			Thread.sleep(3000);
			
			WebDriverWait btnHold = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnHold.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Hold']"))).click();
			
			Thread.sleep(5000);
			
			WebDriverWait gridIcon = new WebDriverWait(driver, Duration.ofSeconds(30));
			gridIcon.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='app']/div[@class='top-nav']/i"))).click();
			
			Thread.sleep(5000);
			
			WebElement element = driver.findElement(By.xpath("//div[text()='Work in Progress']"));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
			
			Thread.sleep(6000);
			
			WebDriverWait btnRefresh = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnRefresh.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//div[contains(@class,'events tether-target tether-o')]/following-sibling::div//button)[1]"))).click();
			
			WebDriverWait viewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
			viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='Enrollment']/preceding::a[contains(text(),'Review - Enrollment Approval')]"))).click();
			
			WebDriverWait commentsField = new WebDriverWait(driver, Duration.ofSeconds(30));
			commentsField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Comments']/following::textarea"))).clear();
			
			WebDriverWait comment = new WebDriverWait(driver, Duration.ofSeconds(30));
			comment.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Comments']/following::textarea"))).sendKeys(txtRelease);
			
			Thread.sleep(3000);
			
			WebDriverWait btnRelease = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnRelease.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Release']"))).click();
			
			Thread.sleep(4000);
			
			WebDriverWait gridIconClick = new WebDriverWait(driver, Duration.ofSeconds(30));
			gridIconClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='app']/div[@class='top-nav']/i"))).click();
			
			Thread.sleep(5000);
			
			WebDriverWait enrollmentDashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
			enrollmentDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Enrollments']"))).click();
			
			Thread.sleep(9000);
			
			WebDriverWait drp_unitName = new WebDriverWait(driver, Duration.ofSeconds(30));
			drp_unitName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[@data-placeholder='Any']/preceding-sibling::span[text()='Unit'])[1]"))).click();
			Thread.sleep(3000);
			
			WebDriverWait drp_unitName_search = new WebDriverWait(driver, Duration.ofSeconds(30));
			drp_unitName_search.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='Search']"))).sendKeys(unitName);
			Thread.sleep(3000);
			
			WebDriverWait drp_select_unitName = new WebDriverWait(driver, Duration.ofSeconds(30));
			drp_select_unitName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='"+unitName+"']"))).click();
			
			WebDriverWait viewLinkTwo = new WebDriverWait(driver, Duration.ofSeconds(70));
			viewLinkTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/p[text()='"+unitName+"']/parent::td/parent::tr/td//div/p/a[text()='View']"))).click();
			Thread.sleep(3000);
		}
		public static void rejectAndResubmitEnrollment(String unitName,String txtResubmit,WebDriver driver) throws InterruptedException, IOException
		{
			String filepath = "C:\\Selenium Training\\SeleniumWebDriver\\AssurifiedAutomationPOC\\testData\\AssurifiedTestData.xlsx";
			String userCredentialsSheet = "User Credentials";
			String siteCredentialsSheet = "Site Credentials";
			
			//Get Data From Excel
			ExcelUtility utility = new ExcelUtility(filepath);
			String externalSite = utility.getCellValue(siteCredentialsSheet, 2, 3);
			String adminUsername = utility.getCellValue(userCredentialsSheet, 4, 2);
			String adminPassword = utility.getCellValue(userCredentialsSheet, 4, 3);
			
			Thread.sleep(3000);
			
			WebDriverWait btnReject = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnReject.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Reject']"))).click();
			
			Thread.sleep(5000);
			
			
			//Approver Window
			String windowHandle = driver.getWindowHandle();
			
			//Login as Admin User
			ChromeOptions options = new ChromeOptions();
			options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
			options.setExperimentalOption("useAutomationExtension", false);
			
			WebDriverManager.chromedriver().setup();
			WebDriver driverTwo = new ChromeDriver(options);
			
			driverTwo.get(externalSite);
			driverTwo.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driverTwo.manage().window().maximize();
			
			String targetWindow = driverTwo.getWindowHandle();
			driverTwo.switchTo().window(targetWindow);
			
			LoginPage lp = new LoginPage(driverTwo);
			lp.sendUsername(adminUsername);
			lp.sendPassword(adminPassword);
			
			WebDriverWait login = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			login.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@name='action']"))).click();
			
			WebDriverWait artPortalLink = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			artPortalLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//div[text()='ART Operations Portal'])[1]"))).click();
			
			WebDriverWait gridIcon = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			gridIcon.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='app']/div[@class='top-nav']/i"))).click();
			
			WebDriverWait interSite = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			interSite.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='art.assurified.com']"))).click();
			

			Set<String> windowHandles = driverTwo.getWindowHandles();
			// Convert Set to List
			List<String> windowList = new ArrayList<>(windowHandles);
			driverTwo.switchTo().window(windowList.get(1));
			
			
			WebDriverWait gridIconClick = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			gridIconClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='IconWidget---medium IconWidget---inDarkBackground']"))).click();

			WebDriverWait enrollmentDashboard = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			enrollmentDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Enrollments']"))).click();
			
			Thread.sleep(9000);
			
			WebDriverWait drp_status = new WebDriverWait(driverTwo, Duration.ofSeconds(70));
			drp_status.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[text()='Status'])[1]"))).click();
			Thread.sleep(3000);
			
			WebDriverWait selectRejectedStatus = new WebDriverWait(driverTwo, Duration.ofSeconds(70));
			selectRejectedStatus.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Rejected']"))).click();
			
			WebDriverWait refreshIcon = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			refreshIcon.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'Button---btn_wrapper Button---default_direction appian-context-last')]/button"))).click();
			
			WebDriverWait drp_unitName = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			drp_unitName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[@data-placeholder='Any']/preceding-sibling::span[text()='Unit'])[1]"))).click();
			
			Thread.sleep(4000);
			
			WebDriverWait drp_unitName_search = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			drp_unitName_search.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='Search']"))).sendKeys(unitName);
			Thread.sleep(3000);
			
			WebDriverWait drp_select_unitName = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			drp_select_unitName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='"+unitName+"']"))).click();
			
			Thread.sleep(4000);
			
			WebDriverWait viewLink = new WebDriverWait(driverTwo, Duration.ofSeconds(70));
			viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/p[text()='"+unitName+"']/parent::td/parent::tr/td//div/p/a[text()='View']"))).click();
			
			Thread.sleep(2000);
			
			WebDriverWait comment = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			comment.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/following::textarea"))).sendKeys(txtResubmit);
			
			Thread.sleep(3000);
			
			WebDriverWait btnResubmit = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnResubmit.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Resubmit']"))).click();
			
			Thread.sleep(2000);
			
			//Close the second chrome browser
			driverTwo.quit();
			
			//Close the first chrome browser
			driver.switchTo().window(windowHandle);
			
			Thread.sleep(5000);
			
			WebDriverWait btnRefresh = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnRefresh.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'Button---btn_wrapper Button---default_direction appian-context-last-in-list Button---in_align_end Button---inSideBySide Button---pointer_events T')]/button"))).click();
			
			WebDriverWait viewLinkTwo = new WebDriverWait(driver, Duration.ofSeconds(70));
			viewLinkTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/p[text()='"+unitName+"']/parent::td/parent::tr/td//div/p/a[text()='View']"))).click();
			Thread.sleep(3000);
		}
		public static void holdAndReleaseClaim(String unitName,String propertyName,String txtRelease,WebDriver driver,boolean isApprover) throws InterruptedException
		{
			Thread.sleep(3000);
			
			WebDriverWait btnHold = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnHold.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Hold']"))).click();
			
			Thread.sleep(5000);
			
			if(isApprover)
			{
				//Scroll up to the top of the page
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("window.scrollTo(0, 0);");
				
				WebDriverWait gridIcon = new WebDriverWait(driver, Duration.ofSeconds(30));
				gridIcon.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[@class='IconWidget---medium IconWidget---inDarkBackground']//*)[1]/parent::span"))).click();
				
				WebElement element = driver.findElement(By.xpath("//strong[text()='Products']/preceding::strong[text()='Work In Progress']"));
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
				
				WebDriverWait drp_entity = new WebDriverWait(driver, Duration.ofSeconds(30));
				drp_entity.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Entity']"))).click();
				
				WebDriverWait selectEntity = new WebDriverWait(driver, Duration.ofSeconds(30));
				selectEntity.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Claims']/parent::div"))).click();
				
				WebDriverWait viewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
				viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(text(),'Approval for Claims')]"))).click();
				
				WebDriverWait comment = new WebDriverWait(driver, Duration.ofSeconds(30));
				comment.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/following::textarea"))).clear();
				
				WebDriverWait commentField = new WebDriverWait(driver, Duration.ofSeconds(30));
				commentField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/following::textarea"))).sendKeys(txtRelease);
				
				Thread.sleep(2000);
				
				WebDriverWait btnRelease = new WebDriverWait(driver, Duration.ofSeconds(30));
				btnRelease.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Release']"))).click();
				
				WebDriverWait gridIconClick = new WebDriverWait(driver, Duration.ofSeconds(30));
				gridIconClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[@class='IconWidget---medium IconWidget---inDarkBackground']//*)[1]/parent::span"))).click();
				
				WebDriverWait claimDashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
				claimDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Claims']"))).click();
				
				Thread.sleep(5000);
				
				WebDriverWait viewLinkTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
				viewLinkTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='"+unitName+"']/parent::td/parent::tr/td/div/p/a[text()='View']"))).click();
				
				WebDriverWait comments = new WebDriverWait(driver, Duration.ofSeconds(70));
				comments.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/following::textarea"))).click();
				
				Thread.sleep(2000);
				
			}
			
			else
			{
			WebDriverWait gridIcon = new WebDriverWait(driver, Duration.ofSeconds(30));
			gridIcon.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='app']/div[@class='top-nav']/i"))).click();
			
			Thread.sleep(5000);
			
			WebElement element = driver.findElement(By.xpath("//div[text()='Work in Progress']"));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
			
			Thread.sleep(6000);
			
			WebElement btnRefresh = driver.findElement(By.xpath("(//span[@class='Button---accessibilityhidden' and text()='Refresh'])[1]/parent::button"));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnRefresh);
			
			WebDriverWait viewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
			viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='Claims']/ancestor::td/preceding-sibling::td//a[contains(text(),'Manual Claim Creation')]"))).click();
			
			WebDriverWait commentsField = new WebDriverWait(driver, Duration.ofSeconds(30));
			commentsField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Comments']/following::textarea"))).clear();
			
			WebDriverWait comment = new WebDriverWait(driver, Duration.ofSeconds(30));
			comment.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Comments']/following::textarea"))).sendKeys(txtRelease);
			
			Thread.sleep(4000);
			
			WebElement btnRelease = driver.findElement(By.xpath("//span[text()='Release']"));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnRelease);
			
			Thread.sleep(4000);
			
			WebDriverWait gridIconClick = new WebDriverWait(driver, Duration.ofSeconds(30));
			gridIconClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='app']/div[@class='top-nav']/i"))).click();
			
			Thread.sleep(5000);
			
			WebDriverWait claimsDashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
			claimsDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Claims']"))).click();
			
			Thread.sleep(9000);
			
			WebDriverWait drp_propertyName = new WebDriverWait(driver, Duration.ofSeconds(30));
			drp_propertyName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Policy / Declaration Number']/parent::span/parent::div/parent::div/parent::div/parent::div/following-sibling::div[1]//span[text()='Property Name']"))).click();
			Thread.sleep(3000);
			
			WebDriverWait drp_select_propertyName = new WebDriverWait(driver, Duration.ofSeconds(30));
			drp_select_propertyName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='"+propertyName+"']"))).click();
			
			WebDriverWait viewLinkTwo = new WebDriverWait(driver, Duration.ofSeconds(70));
			viewLinkTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/p[text()='"+unitName+"']/parent::td/parent::tr/td//div/p/a[text()='View']"))).click();
			Thread.sleep(3000);
			}
		}
		public static void rejectAndResubmitClaim(String unitName,String txtResubmit,WebDriver driver) throws InterruptedException, IOException
		{
			String filepath = "C:\\Selenium Training\\SeleniumWebDriver\\AssurifiedAutomationPOC\\testData\\AssurifiedTestData.xlsx";
			String userCredentialsSheet = "User Credentials";
			String siteCredentialsSheet = "Site Credentials";
			
			//Get Data From Excel
			ExcelUtility utility = new ExcelUtility(filepath);
			String externalSite = utility.getCellValue(siteCredentialsSheet, 2, 3);
			String externalUsername = utility.getCellValue(userCredentialsSheet, 3, 2);
			String externalPassword = utility.getCellValue(userCredentialsSheet, 3, 3);
			
			Thread.sleep(3000);
			
			WebDriverWait btnReject = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnReject.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Reject']"))).click();
			
			Thread.sleep(5000);
			
			
			//Approver Window
			String windowHandle = driver.getWindowHandle();
			
			//Login as External User
			ChromeOptions options = new ChromeOptions();
			options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
			options.setExperimentalOption("useAutomationExtension", false);
			
			WebDriverManager.chromedriver().setup();
			WebDriver driverTwo = new ChromeDriver(options);
			
			driverTwo.get(externalSite);
			driverTwo.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driverTwo.manage().window().maximize();
			
			String targetWindow = driverTwo.getWindowHandle();
			driverTwo.switchTo().window(targetWindow);
			
			LoginPage lp = new LoginPage(driverTwo);
			lp.sendUsername(externalUsername);
			lp.sendPassword(externalPassword);
			
			WebDriverWait login = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			login.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@name='action']"))).click();
			
			WebDriverWait artPortalLink = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			artPortalLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//div[text()='ART Operations Portal'])[1]"))).click();
			
			WebDriverWait gridIcon = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			gridIcon.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='app']/div[@class='top-nav']/i"))).click();
			
			WebDriverWait claimDashboard = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			claimDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Claims']"))).click();
			
			Thread.sleep(5000);
			
			WebDriverWait drp_unitName = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			drp_unitName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[@data-placeholder='Any']/preceding-sibling::span[text()='Unit'])[2]"))).click();
			Thread.sleep(3000);
			
			WebDriverWait drp_unitName_search = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			drp_unitName_search.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='Search']"))).sendKeys(unitName);
			Thread.sleep(3000);
			
			WebDriverWait drp_select_unitName = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			drp_select_unitName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='"+unitName+"']"))).click();
			
			WebDriverWait viewLink = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='"+unitName+"']/parent::td/parent::tr/td/div/p/a[text()='View']"))).click();
			
			WebDriverWait commentsField = new WebDriverWait(driverTwo, Duration.ofSeconds(70));
			commentsField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//Strong[text()='Comments']/following::textarea"))).sendKeys(txtResubmit);
			
			Thread.sleep(2000);
			
			WebDriverWait btnApprove = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Approve']"))).click();
					
			Thread.sleep(2000);
			
			//Close the second chrome browser
			driverTwo.quit();
			
			//Close the first chrome browser
			driver.switchTo().window(windowHandle);
			
			Thread.sleep(6000);
			
			WebDriverWait btnRefresh = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnRefresh.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'Button---btn_wrapper Button---default_direction appian-context-l')]//button"))).click();
			
			WebDriverWait viewLinkTwo = new WebDriverWait(driver, Duration.ofSeconds(70));
			viewLinkTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/p[text()='"+unitName+"']/parent::td/parent::tr/td//div/p/a[text()='View']"))).click();
			Thread.sleep(3000);
		}
		public static void holdAndReleaseInvoice(String amount,String propertyName,String txtRelease,WebDriver driver,boolean isApprover) throws InterruptedException
		{
			int invAmt = Integer.valueOf(amount);
			String invoiceAmount = BaseClass.invoiceAmountFormat(invAmt);
			Thread.sleep(2000);
			
			WebDriverWait btnHold = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnHold.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Hold']"))).click();
			
			Thread.sleep(9000);
			

			if(isApprover)
			{
				WebDriverWait gridIcon = new WebDriverWait(driver, Duration.ofSeconds(30));
				gridIcon.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='app']/div[@class='top-nav']/i"))).click();
				
				Thread.sleep(5000);
				
				WebElement element = driver.findElement(By.xpath("//div[text()='Work in Progress']"));
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
				
				Thread.sleep(6000);
				
				WebElement btnRefresh = driver.findElement(By.xpath("(//span[@class='Button---accessibilityhidden' and text()='Refresh'])[1]/parent::button"));
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnRefresh);
				
				WebDriverWait viewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
				viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='Invoices']/ancestor::td/preceding-sibling::td//a[contains(text(),'Review of Invoice')]"))).click();
				
				WebDriverWait commentsField = new WebDriverWait(driver, Duration.ofSeconds(30));
				commentsField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Comments']/following::textarea"))).clear();
				
				WebDriverWait comment = new WebDriverWait(driver, Duration.ofSeconds(30));
				comment.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Comments']/following::textarea"))).sendKeys(txtRelease);
				
				Thread.sleep(4000);
				
				WebElement btnRelease = driver.findElement(By.xpath("//span[text()='Release']"));
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnRelease);
				
				Thread.sleep(4000);
				
				WebDriverWait gridIconClick = new WebDriverWait(driver, Duration.ofSeconds(30));
				gridIconClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='app']/div[@class='top-nav']/i"))).click();
				
				WebDriverWait invoicesDashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
				invoicesDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Invoices']"))).click();
				
				WebDriverWait viewLinkTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
				viewLinkTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='"+invoiceAmount+"']/parent::td/preceding-sibling::td/p[text()='"+propertyName+"']/parent::td/preceding-sibling::td//a[text()='View']"))).click();
				
				WebDriverWait commentClick = new WebDriverWait(driver, Duration.ofSeconds(70));
				commentClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Comments are required in order to either hold or reject an Invoice']/preceding-sibling::div/textarea"))).click();
				
				Thread.sleep(3000);
			}
			
			else
			{
			WebDriverWait gridIcon = new WebDriverWait(driver, Duration.ofSeconds(30));
			gridIcon.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[@class='IconWidget---medium IconWidget---inDarkBackground']//*)[1]/parent::span"))).click();
			
			Thread.sleep(5000);
			
			WebElement element = driver.findElement(By.xpath("//strong[text()='Products']/preceding::strong[text()='Work In Progress']"));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
			
			WebDriverWait drp_entity = new WebDriverWait(driver, Duration.ofSeconds(30));
			drp_entity.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Entity']"))).click();
			
			WebDriverWait selectEntity = new WebDriverWait(driver, Duration.ofSeconds(30));
			selectEntity.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Invoices']/parent::div"))).click();
			
			WebDriverWait viewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
			viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(text(),'Create a new Invoice')]"))).click();
			
			WebDriverWait clearComments = new WebDriverWait(driver, Duration.ofSeconds(70));
			clearComments.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(text(),'Comments')]/preceding-sibling::div//textarea"))).clear();
			
			WebDriverWait comments = new WebDriverWait(driver, Duration.ofSeconds(70));
			comments.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(text(),'Comments')]/preceding-sibling::div//textarea"))).sendKeys(txtRelease);
			
			WebDriverWait btnRelease = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnRelease.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Release']"))).click();
			
			WebDriverWait gridIconClick = new WebDriverWait(driver, Duration.ofSeconds(30));
			gridIconClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[@class='IconWidget---medium IconWidget---inDarkBackground']//*)[1]/parent::span"))).click();
			
			WebDriverWait invoiceDashboard = new WebDriverWait(driver, Duration.ofSeconds(10));
			invoiceDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Invoices']"))).click();
			
			WebDriverWait drp_propertyName = new WebDriverWait(driver, Duration.ofSeconds(30));
			drp_propertyName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[text()='Property Name'])[1]"))).click();
			
			WebDriverWait propertySearch = new WebDriverWait(driver, Duration.ofSeconds(30));
			propertySearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='Search']"))).sendKeys(propertyName);
			
			WebDriverWait selectProperty = new WebDriverWait(driver, Duration.ofSeconds(30));
			selectProperty.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='"+propertyName+"']/parent::div"))).click();
			
			WebDriverWait viewLinkTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
			viewLinkTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='"+invoiceAmount+"']/parent::td/preceding-sibling::td/p[text()='"+propertyName+"']/parent::td/preceding-sibling::td//a[text()='View']"))).click();
			
			Thread.sleep(2000);
			}
		}
		public static void rejectAndResubmitInvoice(String invoiceAmount,String propertyName,String txtResubmit,WebDriver driver) throws InterruptedException, IOException
		{
			String filepath = "C:\\Selenium Training\\SeleniumWebDriver\\AssurifiedAutomationPOC\\testData\\AssurifiedTestData.xlsx";
			String userCredentialsSheet = "User Credentials";
			String siteCredentialsSheet = "Site Credentials";
			
			//Get Data From Excel
			ExcelUtility utility = new ExcelUtility(filepath);
			String internalSite = utility.getCellValue(siteCredentialsSheet, 1, 3);
			String externalSite = utility.getCellValue(siteCredentialsSheet, 2, 3);
			String initiatorUsername = utility.getCellValue(userCredentialsSheet, 1, 2);
			String initiatorPassword = utility.getCellValue(userCredentialsSheet, 1, 3);
			
			Thread.sleep(3000);
			
			WebDriverWait btnReject = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnReject.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Reject']"))).click();
			
			Thread.sleep(5000);
			
			
			//Approver Window
			String windowHandle = driver.getWindowHandle();
			
			//Login as External User
			ChromeOptions options = new ChromeOptions();
			options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
			options.setExperimentalOption("useAutomationExtension", false);
			
			WebDriverManager.chromedriver().setup();
			WebDriver driverTwo = new ChromeDriver(options);
			
			driverTwo.get(externalSite);
			driverTwo.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driverTwo.manage().window().maximize();
			
			String targetWindow = driverTwo.getWindowHandle();
			driverTwo.switchTo().window(targetWindow);
			
			LoginPage lp = new LoginPage(driverTwo);
			lp.sendUsername(initiatorUsername);
			lp.sendPassword(initiatorPassword);
			lp.login(internalSite);
			
			WebDriverWait invoiceDashboard = new WebDriverWait(driverTwo, Duration.ofSeconds(10));
			invoiceDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Invoices']"))).click();
			
			WebDriverWait drp_propertyName = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			drp_propertyName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[text()='Property Name'])[1]"))).click();
			
			WebDriverWait propertySearch = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			propertySearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='Search']"))).sendKeys(propertyName);
			
			WebDriverWait selectProperty = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			selectProperty.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='"+propertyName+"']/parent::div"))).click();
			
			WebDriverWait viewLink = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='"+invoiceAmount+"']/parent::td/preceding-sibling::td/p[text()='"+propertyName+"']/parent::td/preceding-sibling::td//a[text()='View']"))).click();
			
			WebDriverWait comments = new WebDriverWait(driverTwo, Duration.ofSeconds(70));
			comments.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/following::textarea"))).sendKeys(txtResubmit);
			
			WebDriverWait btnResubmit = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
			btnResubmit.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Resubmit']"))).click();
			
			Thread.sleep(2000);
			
			//Close the second chrome browser
			driverTwo.quit();
			
			//Close the first chrome browser
			driver.switchTo().window(windowHandle);
			
			Thread.sleep(4000);
			
			WebDriverWait btnRefresh = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnRefresh.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//div[contains(@class,'Button---btn_wrapper Button---default_direction appian-context-l')]//button)[5]"))).click();
			
			WebDriverWait viewLinkTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
			viewLinkTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='"+invoiceAmount+"']/parent::td/preceding-sibling::td/p[text()='"+propertyName+"']/parent::td/preceding-sibling::td//a[text()='View']"))).click();
			
			Thread.sleep(2000);
		}
	}

