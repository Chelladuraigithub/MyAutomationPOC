package pageObjects;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import testBase.BaseClass;
import utilities.ConfigReader;
import utilities.ExcelUtility;

public class EnrollmentPage extends BasePage
{

	public EnrollmentPage(WebDriver driver) 
	{
		super(driver);
	}
	
	String externalSite;
	String interSite;
	String unitLeaseSite;
	String adminSite;
	
	@FindBy(xpath="//button[@name='action']")
	WebElement login;
	
	@FindBy(xpath="(//div[text()='ART Operations Portal'])[1]")
	WebElement artPortalLink;
	
	@FindBy(xpath="//div[@id='app']/div[@class='top-nav']/i")
	WebElement gridIcon;
	
	@FindBy(xpath="//div[text()='art.assurified.com']")
	WebElement internalSite;
	
	@FindBy(xpath="//input[@class='TextInput---text TextInput---align_start']")
	WebElement unitNumber;
	
	@FindBy(xpath="//span[text()='Create']")
	WebElement btnCreate;
	
	@FindBy(xpath="//label[text()='Rent Amount']/parent::div/following-sibling::div/div/input")
	WebElement rentAmount;
	
	@FindBy(xpath="//label[text()='PMS ID']/parent::div/following-sibling::div/div/input")
	WebElement pmsID;
	
	@FindBy(xpath="//label[text()='Unpaid Rent at Moveout']/parent::div/following-sibling::div/div/input")
	WebElement unpaidRent;
	
	@FindBy(xpath="//label[text()='Unpaid other at moveout']/parent::div/following-sibling::div/div/input")
	WebElement unpaidOther;
	
	@FindBy(xpath="//label[text()='Unpaid other post moveout']/parent::div/following-sibling::div/div/input")
	WebElement unpaidPost;
	
	@FindBy(xpath="//label[text()='recoveryamount']/parent::div/following-sibling::div/div/input")
	WebElement recoveryAmount;
	
	@FindBy(xpath="//label[text()='Deposit Offered']/parent::div/following-sibling::div/div/input")
	WebElement depositOffered;
	
	@FindBy(xpath="//a[contains(@class,'LinkedItem---standalone_richtext_link LinkedItem---inDarkBackground element')]/span/*")
	WebElement adminGridIcon;
	
	@FindBy(xpath="//label[text()='Embedded']")
	WebElement modelType;
	
	public void enrollmentCreation(String propName,String customerName,String propertySearchKey,String unitSearchKey,String unitName,String rent,String pmsId,String unpaidRentAmount,String unpaidOtherAmount,String unpaidPostAmount,String recyAmount,String deposit) throws InterruptedException
	{
		
		String currentMonth = BaseClass.getCurrentMonth();
		String currentYear = BaseClass.getCurrentYear();
		
		String leaseStMonth = BaseClass.getLeaseStartMonth();
		String leaseEdMonth = BaseClass.getLeaseEndMonth();
		String leaseMoveInMonth = BaseClass.getLeaseMoveInMonth();
		String leaseMoveOutMonth = BaseClass.getLeaseMoveOutMonth();
		
		String leaseStDate = BaseClass.getLeaseStartDate();
		String leaseEdDate = BaseClass.getLeaseEndDate();
		String leaseMoveInDate = BaseClass.getMoveInDate();
		String leaseMoveOutDate = BaseClass.getMoveOutDate();
		
		String leaseEdYear = BaseClass.getLeaseEndYear();

		String propertyCustomerName = propName +" -"+customerName;
		
		login.click();
		artPortalLink.click();
		gridIcon.click();
		internalSite.click();
		
		Set<String> windowIds = driver.getWindowHandles();
		List<String> windowList = new ArrayList<String>(windowIds);
		externalSite = windowList.get(0);
		interSite = windowList.get(1);
		driver.switchTo().window(interSite);
		
		WebDriverWait navigateIcon = new WebDriverWait(driver, Duration.ofSeconds(50));
		navigateIcon.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='VirtualNavigationLayout---header']/descendant::nav[2]/div[contains(@class,'VirtualNavigationHeaderLayout_MERCURY---minimize VirtualNavigationHeaderLayout_MERCURY---co')]//button"))).click();
		
		WebDriverWait siteLink = new WebDriverWait(driver, Duration.ofSeconds(10));
		siteLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Insert Data']"))).click();
		
		Set<String> windows = driver.getWindowHandles();
		List<String> winList = new ArrayList<String>(windows);
		unitLeaseSite = winList.get(2);
		driver.switchTo().window(unitLeaseSite);
		
		//Unit Creation
		
		WebDriverWait unit = new WebDriverWait(driver, Duration.ofSeconds(10));
		unit.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[text()='Unit'])[2]"))).click();
		
		WebDriverWait drp_property = new WebDriverWait(driver, Duration.ofSeconds(10));
		drp_property.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Select a Property']"))).click();
		
		WebDriverWait propertySearch = new WebDriverWait(driver, Duration.ofSeconds(10));
		propertySearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='Search']"))).sendKeys(propertySearchKey);
		
		System.out.println(propertyCustomerName);
		
		WebDriverWait propertyName = new WebDriverWait(driver, Duration.ofSeconds(10));
		propertyName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+propertyCustomerName+"']"))).click();
		
		unitNumber.sendKeys(unitName);
		BaseClass.setData("unitName",unitName);
		btnCreate.click();
		
		//Lease Creation
		Thread.sleep(5000);
		WebDriverWait lease = new WebDriverWait(driver, Duration.ofSeconds(10));
		lease.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[text()='Lease'])[2]"))).click();
		
		WebDriverWait drp_lease_property = new WebDriverWait(driver, Duration.ofSeconds(10));
		drp_lease_property.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Select a property']"))).click();
		
		WebDriverWait leasePropertySearch = new WebDriverWait(driver, Duration.ofSeconds(10));
		leasePropertySearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='Search']"))).sendKeys(propertySearchKey);
		
		WebDriverWait leasePropertyName = new WebDriverWait(driver, Duration.ofSeconds(10));
		leasePropertyName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+propertyCustomerName+"']"))).click();
		Thread.sleep(3000);
		
		//Select Unit Name
		
		WebDriverWait drp_lease_unit = new WebDriverWait(driver, Duration.ofSeconds(30));
		drp_lease_unit.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='FieldLayout---label_above']/span[text()='Unit']/parent::div/following-sibling::div/div/div/div/span[text()='Select a Unit']"))).click();
		Thread.sleep(3000);
		
		if(propName.equals("Rose Garden Estate") || propName.equals("Queenberry Estate") || propName.equals("Shymala Towers"))
		{
			WebDriverWait leaseUnitSearch = new WebDriverWait(driver, Duration.ofSeconds(30));
			leaseUnitSearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='TextInput---input_icon_wrapper TextInput---show_data_icon']/div/input[@placeholder='Search']"))).sendKeys(unitSearchKey);
			Thread.sleep(3000);
		}
		
		WebDriverWait leaseUnitName = new WebDriverWait(driver, Duration.ofSeconds(30));
		leaseUnitName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+unitName+"']"))).click();
		
		rentAmount.sendKeys(rent);
		pmsID.sendKeys(pmsId);
		unpaidRent.sendKeys(unpaidRentAmount);
		unpaidOther.sendKeys(unpaidOtherAmount);
		unpaidPost.sendKeys(unpaidPostAmount);
		recoveryAmount.sendKeys(recyAmount);
		modelType.click();

		// Lease Start Date
		
		WebDriverWait leaseStartDatePicker = new WebDriverWait(driver, Duration.ofSeconds(30));
		leaseStartDatePicker.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Lease start Date']/parent::div/following-sibling::div/div/div/button"))).click();
		Thread.sleep(3000);
		
		WebDriverWait searchMonth = new WebDriverWait(driver, Duration.ofSeconds(30));
		searchMonth.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+currentMonth+"']"))).click();
		
		WebDriverWait leaseStartMonth = new WebDriverWait(driver, Duration.ofSeconds(30));
		leaseStartMonth.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+leaseStMonth+"']"))).click();
		
		WebDriverWait leaseStartDate = new WebDriverWait(driver, Duration.ofSeconds(30));
		leaseStartDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='"+leaseStDate+"']/parent::button"))).click();
		
		//Lease End Date
		
		WebDriverWait leaseEndDatePicker = new WebDriverWait(driver, Duration.ofSeconds(30));
		leaseEndDatePicker.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Lease End Date']/parent::div/following-sibling::div/div/div/button"))).click();
		Thread.sleep(3000);
		
		WebDriverWait searchMonthTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
		searchMonthTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+currentMonth+"']"))).click();
		
		WebDriverWait leaseEndMonth = new WebDriverWait(driver, Duration.ofSeconds(30));
		leaseEndMonth.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+leaseEdMonth+"']"))).click();
		
		WebDriverWait searchYearTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
		searchYearTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+currentYear+"']"))).click();
		
		WebDriverWait leaseEndYear = new WebDriverWait(driver, Duration.ofSeconds(30));
		leaseEndYear.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+leaseEdYear+"']"))).click();
		
		WebDriverWait leaseEndDate = new WebDriverWait(driver, Duration.ofSeconds(30));
		leaseEndDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='"+leaseEdDate+"']/parent::button"))).click();
		
		
		//Move In Date
		
		WebDriverWait moveInDatePicker = new WebDriverWait(driver, Duration.ofSeconds(30));
		moveInDatePicker.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Move in Date']/parent::div/following-sibling::div/div/div/button"))).click();
		Thread.sleep(3000);
		
		WebDriverWait searchMonthThree = new WebDriverWait(driver, Duration.ofSeconds(30));
		searchMonthThree.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+currentMonth+"']"))).click();
		
		WebDriverWait moveInMonth = new WebDriverWait(driver, Duration.ofSeconds(30));
		moveInMonth.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+leaseMoveInMonth+"']"))).click();
		
		WebDriverWait moveInDate = new WebDriverWait(driver, Duration.ofSeconds(30));
		moveInDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='"+leaseMoveInDate+"']/parent::button"))).click();
		
		
		//Move Out Date
		
		WebDriverWait moveOutDatePicker = new WebDriverWait(driver, Duration.ofSeconds(30));
		moveOutDatePicker.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Move out Date']/parent::div/following-sibling::div/div/div/button"))).click();
		Thread.sleep(3000);
		
		WebDriverWait searchMonthFour = new WebDriverWait(driver, Duration.ofSeconds(30));
		searchMonthFour.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+currentMonth+"']"))).click();
		
		WebDriverWait moveOutMonth = new WebDriverWait(driver, Duration.ofSeconds(30));
		moveOutMonth.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+leaseMoveOutMonth+"']"))).click();
		
		WebDriverWait moveOutDate = new WebDriverWait(driver, Duration.ofSeconds(30));
		moveOutDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='"+leaseMoveOutDate+"']/parent::button"))).click();
		
		depositOffered.sendKeys(deposit);
		WebDriverWait cohort = new WebDriverWait(driver, Duration.ofSeconds(30));
		Thread.sleep(3000);
		cohort.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Cohort']/parent::div/following-sibling::div/div/div/div/span[text()='Pick Cohort Value']"))).click();
		WebDriverWait cohortValue = new WebDriverWait(driver, Duration.ofSeconds(30));
		Thread.sleep(3000);
		cohortValue.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Flat']"))).click();
		
		btnCreate.click();
		adminSite = winList.get(1);
		driver.switchTo().window(adminSite);
		adminGridIcon.click();
		
		WebDriverWait adminDashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
		adminDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Admin']"))).click();
		
		Thread.sleep(8000);
		
		WebDriverWait createEnrollmentAction = new WebDriverWait(driver, Duration.ofSeconds(30));
		createEnrollmentAction.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Create Enrollments']/ancestor::td/following-sibling::td/following-sibling::td/following-sibling::td/following-sibling::td/div/div/button"))).click();
		
		Thread.sleep(2000);
		
		System.out.println("TDR Enrollment Created Successfully");
	}
	
	public void enrollmentApproval(String unitName,String comments,String propertyName) throws InterruptedException, IOException
	{
		String filepath = "C:\\Selenium Training\\SeleniumWebDriver\\AssurifiedAutomationPOC\\testData\\AssurifiedTestData.xlsx";
		String userCredentialsSheet = "User Credentials";
		String siteCredentialsSheet = "Site Credentials";
		
		//Get Data From Excel
		ExcelUtility utility = new ExcelUtility(filepath);
		String externalSite = utility.getCellValue(siteCredentialsSheet, 2, 3);
		String username = utility.getCellValue(userCredentialsSheet, 4, 2);
		String password = utility.getCellValue(userCredentialsSheet, 4, 3);
		
		login.click();
		WebDriverWait artPortal = new WebDriverWait(driver, Duration.ofSeconds(30));
		artPortal.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//div[text()='ART Operations Portal'])[1]"))).click();
		WebDriverWait gridIconMenu = new WebDriverWait(driver, Duration.ofSeconds(30));
		gridIconMenu.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='app']/div[@class='top-nav']/i"))).click();
		
		WebDriverWait enrollmentDashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
		enrollmentDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Enrollments']"))).click();
		
		Thread.sleep(9000);
		
		WebDriverWait drp_propName = new WebDriverWait(driver, Duration.ofSeconds(30));
		drp_propName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//input[@placeholder='---Search Enrollment ID---']/following::span[@class='MultipleDropdownWidget---inline_label' and text()='Property Name'])[1]"))).click();
		Thread.sleep(2000);
		WebDriverWait drp_select_propName = new WebDriverWait(driver, Duration.ofSeconds(30));
		drp_select_propName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='"+propertyName+"']"))).click();
		Thread.sleep(2000);
		WebDriverWait drp_unitName = new WebDriverWait(driver, Duration.ofSeconds(30));
		drp_unitName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[@data-placeholder='Any']/preceding-sibling::span[text()='Unit'])[1]"))).click();
		Thread.sleep(3000);
		WebDriverWait drp_unitName_search = new WebDriverWait(driver, Duration.ofSeconds(30));
		drp_unitName_search.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='Search']"))).sendKeys(unitName);
		Thread.sleep(3000);
		WebDriverWait drp_select_unitName = new WebDriverWait(driver, Duration.ofSeconds(30));
		drp_select_unitName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='"+unitName+"']"))).click();
		
		WebDriverWait viewLink = new WebDriverWait(driver, Duration.ofSeconds(70));
		viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/p[text()='"+unitName+"']/parent::td/parent::tr/td//div/p/a[text()='View']"))).click();
		Thread.sleep(3000);
		
		WebDriverWait commentsField = new WebDriverWait(driver, Duration.ofSeconds(30));
		commentsField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Comments']/following::textarea"))).sendKeys(comments);
		
		WebDriverWait comment = new WebDriverWait(driver, Duration.ofSeconds(30));
		String comm=comment.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Comments']/following::textarea"))).getText();
		
		if(comm.equalsIgnoreCase(ConfigReader.get("buttonHold")))
		{
			BaseClass.holdAndReleaseEnrollment(unitName,ConfigReader.get("buttonRelease"),driver);
			WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Approve']"))).click();
		}
		else if(comm.equalsIgnoreCase(ConfigReader.get("buttonReject")))
		{
			BaseClass.rejectAndResubmitEnrollment(unitName,ConfigReader.get("buttonResubmit"),driver);
			WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Approve']"))).click();
		}
		else
		{
		WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
		btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Approve']"))).click();
		}
		
		Thread.sleep(3000);
		driver.quit();
		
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
		lp.sendUsername(username);
		lp.sendPassword(password);
		
		WebDriverWait btnContinue = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
		btnContinue.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[text()='Continue']"))).click();
	
		WebDriverWait portalLink = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
		portalLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//div[text()='ART Operations Portal'])[1]"))).click();
		
		WebDriverWait gridLink = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
		gridLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='app']/div[@class='top-nav']/i"))).click();
		
		WebDriverWait intSiteLink = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
		intSiteLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='art.assurified.com']"))).click();
		
		Set<String> windowIds = driverTwo.getWindowHandles();
		List<String> windowList = new ArrayList<String>(windowIds);
		externalSite = windowList.get(0);
		interSite = windowList.get(1);
		driverTwo.switchTo().window(interSite);
		Thread.sleep(5000);
		
		WebDriverWait admin = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
		admin.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(@class,'LinkedItem---standalone_richtext_link LinkedItem---inDarkBackground element')]/span/*"))).click();
		
		WebDriverWait adminDashboard = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
		adminDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Admin']"))).click();
		
		Thread.sleep(8000);
		
		WebDriverWait createEnrollmentAction = new WebDriverWait(driverTwo, Duration.ofSeconds(30));
		createEnrollmentAction.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Enrollments Moveout']/ancestor::td/following-sibling::td/following-sibling::td/following-sibling::td/following-sibling::td/div/div/button"))).click();
		Thread.sleep(2000);
		
		/*
		driver.close();
		driver.switchTo().window(externalSite);
		driver.close();
		*/
		driverTwo.quit();
		System.out.println("TDR Enrollment Approved Successfully");
	}
}
