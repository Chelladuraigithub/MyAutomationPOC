package pageObjects;

import java.awt.AWTException;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import testBase.BaseClass;
import utilities.ConfigReader;


public class CustomerOnboardingPage extends BasePage 
{

	public CustomerOnboardingPage(WebDriver driver) 
	{
		super(driver);
	}
	
	
	@FindBy(xpath="//strong[text()='Customers']")
	WebElement customersDashboard;
	
	@FindBy(xpath="//button[@type='button']/span/span[text()='Onboarding Customer']")
	WebElement customerOnboardingInitiation;
	
	@FindBy(xpath="//div[@class='DropdownWidget---wrapper']/div/div/span[text()='---Select Company---']")
	WebElement drp_customerName;
	
	@FindBy(xpath="//input[@class='TextInput---text TextInput---align_start appian-context-ux-mouse-focus']")
	WebElement searchKey;
	
	@FindBy(xpath="//div[@class='DropdownWidget---wrapper']/div/div/span[text()='---Select Product Type---']")
	WebElement drp_productName;
	
	@FindBy(xpath="//div[@class='DropdownWidget---wrapper']/div/div/span[text()='---Select Product---']")
	WebElement drp_product;
	
	@FindBy(xpath="//div[text()='Add the values for deadline of Claim submission in calendar days.']/preceding-sibling::div/input")
	WebElement thresholdDaysForClaimSubmission;
	
	@FindBy(xpath="//div[text()='Add the values for the Auto approval threshold for Enrollment in business days.']/preceding-sibling::div/input")
	WebElement thresholdDaysForEnrollment;
	
	@FindBy(xpath="//div[text()='Policy Number']/preceding-sibling::div/input")
	WebElement policyDeclarationNumber;
	
	@FindBy(xpath="//button[@class='Button---btn Button---default_direction Button---secondary Button---small Button---minimize_width Button---inModalDialogLayout Button---icon_start']")
	WebElement fileUpload;
	
	@FindBy(xpath="//tr[@data-dnd-name='row 2']/td[@class='EditableGridLayout---reducedPadding']/preceding-sibling::td/div/input")
	WebElement premiumLimit;
	
	@FindBy(xpath="//tr[@data-dnd-name='row 2']/td[@class='EditableGridLayout---reducedPadding']/following-sibling::td/div/input")
	WebElement liabilityLimit;
	
	@FindBy(xpath="//label[text()='Customer Intake Form Complete']")
	WebElement checklistTwo;
	
	@FindBy(xpath="//label[text()='UAT Complete']")
	WebElement checklistThree;
	
	@FindBy(xpath="//input[@placeholder='---Search Customer---']")
	WebElement searchCustomer;
	
	@FindBy(xpath="//span[text()='Search']")
	WebElement btnSearch;
	
	@FindBy(xpath="//span[text()='UPDATE MPA']/parent::span/parent::button")
	WebElement btnMPA;
		
	public void customerOnboardingCreation(String productName,String customerName,String daysForClaim,String daysForClaimSubmission,String daysForEnrollment,String policyDeclNo,String propName,String preLimit,String liaLimit,String comments) throws InterruptedException, AWTException
	{
		
		productName = productName + " - "+ "v1";
		String currentMonth = BaseClass.getCurrentMonth();
		String currentYear = BaseClass.getCurrentYear();
		
		//Get Policy Date Details
		String policyIssMonth = BaseClass.getPolicyIssueMonth();
		String policyStMonth = BaseClass.getPolicyStartMonth();
		String policyEffMonth = BaseClass.getPolicyEffectiveMonth();
		String policyEdMonth = BaseClass.getPolicyEndMonth();
		
		String policyIssDate = BaseClass.getPolicyIssueDate();
		String policyStDate = BaseClass.getPolicyStartDate();
		String policyEffDate = BaseClass.getPolicyEffectiveDate();
		String policyEdDate = BaseClass.getPolicyEndDate();
		
		String propertiesName = propName;
		String custName = customerName;
		BaseClass.setData("PropertyName", propertiesName);
		BaseClass.setData("CustomerName", custName);
		
		customersDashboard.click();
		customerOnboardingInitiation.click();
		drp_customerName.click();
		searchKey.sendKeys(customerName);
		WebDriverWait selectTDR = new WebDriverWait(driver, Duration.ofSeconds(30));
		selectTDR.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+customerName+"']"))).click();
		drp_productName.click();
		WebDriverWait selectTDRTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
		selectTDRTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+ConfigReader.get("productType")+"']"))).click();
		drp_product.click();
		searchKey.sendKeys(productName);
		
		WebDriverWait product = new WebDriverWait(driver, Duration.ofSeconds(30));
		product.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+productName+"']"))).click();
		Thread.sleep(3000);
		
		
		WebDriverWait commentsField = new WebDriverWait(driver, Duration.ofSeconds(30));
		commentsField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/parent::div/following-sibling::div//textarea"))).sendKeys(comments);
		
		WebDriverWait comment = new WebDriverWait(driver, Duration.ofSeconds(30));
		String getComments = comment.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/parent::div/following-sibling::div//textarea"))).getText();
		
		if(getComments.equalsIgnoreCase(ConfigReader.get("buttonHold")))
		{
			BaseClass.holdAndReleaseCustomer(customerName,productName,ConfigReader.get("buttonRelease"), driver,false);
		}
		
		WebDriverWait btnNext = new WebDriverWait(driver, Duration.ofSeconds(30));
		btnNext.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Next']"))).click();
		
		List<WebElement> uploadList = driver.findElements(By.xpath("//button[@class='Button---btn Button---default_direction Button---secondary Button---small Button---minimize_width Button---inModalDialogLayout Button---icon_start']"));
		if(uploadList.size() > 0)
		{
        //Get MPA Date Details
		String signatureMonth = BaseClass.getSignatureMonth();
		String effectMonth = BaseClass.getEffectiveMonth();
		String nonRenewalMonth = BaseClass.getNonRenewalMonth();
		String expirationMonth = BaseClass.getExpirationMonth();
			
		String signatureDate = BaseClass.getSignatureDate();
		String effectDate = BaseClass.getEffectiveDate();
		String nonRenewalDate = BaseClass.getNonRenewableDate();
		String expirationDate = BaseClass.getExpirationDate();
			
		String expirationYear = BaseClass.getExpirationYear();
			
		//1.Signature Date
		WebDriverWait signDate = new WebDriverWait(driver, Duration.ofSeconds(30));
		signDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Signature Date']/parent::div/following-sibling::div//button"))).click();
			
		if(currentMonth.equalsIgnoreCase(signatureMonth))
		{
			WebDriverWait selectSignatureDate = new WebDriverWait(driver, Duration.ofSeconds(30));
				selectSignatureDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='DatePicker---current_month']/span[text()='"+signatureDate+"']"))).click();
		}
		else
		{
			WebDriverWait searchMonth = new WebDriverWait(driver, Duration.ofSeconds(30));
			searchMonth.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+currentMonth+"']"))).click();
			
			WebDriverWait signMonth = new WebDriverWait(driver, Duration.ofSeconds(30));
			signMonth.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+signatureMonth+"']"))).click();
			
			WebDriverWait selectSignatureDate = new WebDriverWait(driver, Duration.ofSeconds(30));
			selectSignatureDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='DatePicker---current_month']/span[text()='"+signatureDate+"']"))).click();
		}
			
		//2.Effective Date
		WebDriverWait effDate = new WebDriverWait(driver, Duration.ofSeconds(30));
		effDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Effective Date']/parent::div/following-sibling::div//button"))).click();
			
		if(currentMonth.equalsIgnoreCase(currentMonth))
		{
			WebDriverWait selectEffectiveDate = new WebDriverWait(driver, Duration.ofSeconds(30));
			selectEffectiveDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='DatePicker---current_month']/span[text()='"+effectDate+"']"))).click();
		}
		else
		{
			WebDriverWait searchMonthTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
			searchMonthTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+currentMonth+"']"))).click();
			
			WebDriverWait effMonth = new WebDriverWait(driver, Duration.ofSeconds(30));
			effMonth.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+effectMonth+"']"))).click();
		
			WebDriverWait selectEffectiveDate = new WebDriverWait(driver, Duration.ofSeconds(30));
			selectEffectiveDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='DatePicker---current_month']/span[text()='"+effectDate+"']"))).click();
		}
		//3.Non Renewal Date
		WebDriverWait nonRenDate = new WebDriverWait(driver, Duration.ofSeconds(30));
		nonRenDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Non-renewal Notification Deadline']/parent::div/following-sibling::div//button"))).click();
		if(currentMonth.equalsIgnoreCase(nonRenewalMonth))
		{
			WebDriverWait selectNonRenewalDate = new WebDriverWait(driver, Duration.ofSeconds(30));
			selectNonRenewalDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='DatePicker---current_month']/span[text()='"+nonRenewalDate+"']"))).click();
		}
		else
		{
			WebDriverWait searchMonthThree = new WebDriverWait(driver, Duration.ofSeconds(30));
			searchMonthThree.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+currentMonth+"']"))).click();
			
			WebDriverWait nonRenMonth = new WebDriverWait(driver, Duration.ofSeconds(30));
			nonRenMonth.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+nonRenewalMonth+"']"))).click();
			
			WebDriverWait selectNonRenewalDate = new WebDriverWait(driver, Duration.ofSeconds(30));
			selectNonRenewalDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='DatePicker---current_month']/span[text()='"+nonRenewalDate+"']"))).click();
		}
			
		//Document Section
			
		WebDriverWait fileUploadClick = new WebDriverWait(driver, Duration.ofSeconds(30));
		fileUploadClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='Button---btn Button---default_direction Button---secondary Button---small Button---minimize_width Button---inModalDialogLayout Button---icon_start']"))).click();
			
		BaseClass.documentUpload();
		Thread.sleep(3000);
			
		//4.Expiration Date
		WebDriverWait expDate = new WebDriverWait(driver, Duration.ofSeconds(30));
		expDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Expiration Date']/parent::div/following-sibling::div//button"))).click();
			
		if(currentMonth.equalsIgnoreCase(expirationMonth))
		{
			WebDriverWait searchYear = new WebDriverWait(driver, Duration.ofSeconds(30));
			searchYear.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+currentYear+"']"))).click();
				
			WebDriverWait expYear = new WebDriverWait(driver, Duration.ofSeconds(30));
			expYear.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+expirationYear+"']"))).click();
				
			WebDriverWait selectExpirationDate = new WebDriverWait(driver, Duration.ofSeconds(30));
			selectExpirationDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='DatePicker---current_month']/span[text()='"+expirationDate+"']"))).click();
		}
		else
		{
			WebDriverWait searchMonthFour = new WebDriverWait(driver, Duration.ofSeconds(30));
			searchMonthFour.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+currentMonth+"']"))).click();
			
			WebDriverWait expireMonth = new WebDriverWait(driver, Duration.ofSeconds(30));
			expireMonth.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+expirationMonth+"']"))).click();
			
			WebDriverWait searchYear = new WebDriverWait(driver, Duration.ofSeconds(30));
			searchYear.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+currentYear+"']"))).click();
			
			WebDriverWait expYear = new WebDriverWait(driver, Duration.ofSeconds(30));
			expYear.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+expirationYear+"']"))).click();
			
			WebDriverWait selectExpirationDate = new WebDriverWait(driver, Duration.ofSeconds(30));
			selectExpirationDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='DatePicker---current_month']/span[text()='"+expirationDate+"']"))).click();
		}
	}
		
			WebDriverWait thresholdDaysForClaim = new WebDriverWait(driver, Duration.ofSeconds(30));
			thresholdDaysForClaim.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Add the values for the Auto approval threshold for claim in business days.']/preceding-sibling::div/input"))).sendKeys(daysForClaim);
			
			thresholdDaysForClaimSubmission.sendKeys(daysForClaimSubmission);
			thresholdDaysForEnrollment.sendKeys(daysForEnrollment);
			
			WebDriverWait claimOverride = new WebDriverWait(driver, Duration.ofSeconds(30));
			claimOverride.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='RadioSelect---choice_pair']/preceding-sibling::div/label[text()='True']"))).click();
			
			WebDriverWait btnNextSecond = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnNextSecond.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Next']"))).click();
			
			WebDriverWait drp_propertyName = new WebDriverWait(driver, Duration.ofSeconds(30));
			drp_propertyName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='DropdownWidget---wrapper']/div/div"))).click();
			
			WebDriverWait propertyName = new WebDriverWait(driver, Duration.ofSeconds(30));
			propertyName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+propName+"']"))).click();
			Thread.sleep(3000);
			
			WebDriverWait drp_section = new WebDriverWait(driver, Duration.ofSeconds(30));
			drp_section.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='DropdownWidget---wrapper']/div/div"))).click();
			
			WebDriverWait sectionName = new WebDriverWait(driver, Duration.ofSeconds(30));
			sectionName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='SN1']"))).click();
			
			// -->1.Policy Issue Date
			
			WebDriverWait policyIssueDate = new WebDriverWait(driver, Duration.ofSeconds(30));
			policyIssueDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Policy Issue Date']/preceding-sibling::div/div/button"))).click();
			
			WebDriverWait searchMonth = new WebDriverWait(driver, Duration.ofSeconds(30));
			searchMonth.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+currentMonth+"']"))).click();
			
			WebDriverWait policyIssueMonth = new WebDriverWait(driver, Duration.ofSeconds(30));
			policyIssueMonth.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+policyIssMonth+"']"))).click();
			
			WebDriverWait selectPolicyIssueDate = new WebDriverWait(driver, Duration.ofSeconds(30));
			selectPolicyIssueDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='DatePicker---current_month']/span[text()='"+policyIssDate+"']"))).click();
			
			
			policyDeclarationNumber.sendKeys(policyDeclNo);
			
			//BaseClass.setData("policyNumber",policyDeclNo);
			
			//Document Upload Section Using Robot Class
			
			fileUpload.click();
			BaseClass.documentUpload();
			Thread.sleep(3000);
			
			WebDriverWait thresholdDaysForClaimTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
			thresholdDaysForClaimTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Add the values for the Auto approval threshold for claim in business days.']/preceding-sibling::div/input"))).sendKeys(daysForClaim);
			thresholdDaysForClaimSubmission.sendKeys(daysForClaimSubmission);
			thresholdDaysForEnrollment.sendKeys(daysForEnrollment);
			
			// -->2.Policy Start Date
			
			WebDriverWait policyStartDate = new WebDriverWait(driver, Duration.ofSeconds(30));
			policyStartDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Policy Start Date']/preceding-sibling::div/div/button"))).click();
							
			WebDriverWait searchMonthTwo = new WebDriverWait(driver, Duration.ofSeconds(30));
			searchMonthTwo.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+currentMonth+"']"))).click();
				
			WebDriverWait policyStartMonth = new WebDriverWait(driver, Duration.ofSeconds(30));
			policyStartMonth.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+policyStMonth+"']"))).click();
							
			WebDriverWait selectPolicyStartDate = new WebDriverWait(driver, Duration.ofSeconds(30));
			selectPolicyStartDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='"+policyStDate+"']/parent::button"))).click();
			
			// -->3.Policy Effective Date
			
			WebDriverWait policyEffectiveDate = new WebDriverWait(driver, Duration.ofSeconds(30));
			policyEffectiveDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Policy Effective date']/preceding-sibling::div/div/button"))).click();
			
			if(currentMonth.equals(policyEffMonth))
			{
				WebDriverWait effectiveDate = new WebDriverWait(driver, Duration.ofSeconds(30));
				effectiveDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='DatePicker---current_month']/span[text()='"+policyEffDate+"']"))).click();
			}
			else
			{
				WebDriverWait searchMonthThree = new WebDriverWait(driver, Duration.ofSeconds(30));
				searchMonthThree.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+currentMonth+"']"))).click();
				
				WebDriverWait effectiveMonth = new WebDriverWait(driver, Duration.ofSeconds(30));
				effectiveMonth.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+policyEffMonth+"']"))).click();
				
				WebDriverWait effectiveDate = new WebDriverWait(driver, Duration.ofSeconds(30));
				effectiveDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='DatePicker---current_month']/span[text()='"+policyEffDate+"']"))).click();
			}
			
			
			// -->4.Policy End Date
			
			WebDriverWait policyEndDate = new WebDriverWait(driver, Duration.ofSeconds(30));
			policyEndDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Policy End Date']/preceding-sibling::div/div/button"))).click();
			
			WebDriverWait searchMonthFour = new WebDriverWait(driver, Duration.ofSeconds(30));
			searchMonthFour.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+currentMonth+"']"))).click();
			
			WebDriverWait endMonth = new WebDriverWait(driver, Duration.ofSeconds(30));
			endMonth.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+policyEdMonth+"']"))).click();
			
			WebDriverWait endDate = new WebDriverWait(driver, Duration.ofSeconds(30));
			endDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='DatePicker---current_month']/span[text()='"+policyEdDate+"']"))).click();
				
			premiumLimit.sendKeys(preLimit);
			liabilityLimit.sendKeys(liaLimit);
			
			WebDriverWait btnNextThree = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnNextThree.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Next']"))).click();
			
			WebDriverWait checklistOne = new WebDriverWait(driver, Duration.ofSeconds(30));
			checklistOne.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Customer Onboarding Checklist Complete']"))).click();
			checklistTwo.click();
			checklistThree.click();
			Thread.sleep(5000);
			
			WebDriverWait btnPreview = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnPreview.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Preview']"))).click();
			
			WebDriverWait btnCreate = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnCreate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Create']"))).click();
			
			WebDriverWait confDialogBox = new WebDriverWait(driver, Duration.ofSeconds(30));
			confDialogBox.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='Button---btn_wrapper Button---minimize_width Button---default_direction appian-context-first-in-list appian-context-last-in-list Button---in_align_end Button---inModalDialogLayout Button---pointer_events']/button[@class='Button---btn Button---default_direction Button---small Button---minimize_width appian-context-first-in-list appian-context-last-in-list Button---inModalDialogLayout Button---icon_only Button---no_label Button---icon_start']"))).click();
			
			System.out.println("TDR Customer Onboarded Successfully");
        }
	
	public void customerOnboardingApproval(String product,String customerName,String approverComments) throws InterruptedException, IOException, AWTException
	{
		product = product + " - "+ "v1";
		System.out.println(product);
		customersDashboard.click();
		searchCustomer.sendKeys(customerName);
		btnSearch.click();
		Thread.sleep(3000);
		
		WebDriverWait viewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
		viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/div/p[text()='"+customerName+"']/preceding::td/div/p/a[text()='View']"))).click();
		
		WebDriverWait lastPage = new WebDriverWait(driver, Duration.ofSeconds(30));
		lastPage.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@aria-label='Last page']"))).click();
		
		Thread.sleep(2000);
		
		WebDriverWait lastPageViewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
		lastPageViewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/div/p[text()='"+product+"']/ancestor::td/preceding-sibling::td/div/p/ancestor::td/preceding-sibling::td/div/p/a[text()='View']"))).click();
		
		WebDriverWait commentsField = new WebDriverWait(driver, Duration.ofSeconds(30));
		commentsField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/parent::div/following-sibling::div//textarea"))).sendKeys(approverComments);
		
		WebDriverWait comment = new WebDriverWait(driver, Duration.ofSeconds(30));
		String getComments = comment.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/parent::div/following-sibling::div//textarea"))).getText();
		
		if(getComments.equalsIgnoreCase(ConfigReader.get("buttonHold")))
		{
			BaseClass.holdAndReleaseCustomer(customerName,product,ConfigReader.get("buttonRelease"), driver,true);
			
			WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Approve']"))).click();
			Thread.sleep(2000);
			System.out.println("TDR Customer Approved Successfully");
		}
		
		else if(getComments.equalsIgnoreCase(ConfigReader.get("buttonReject")))
		{
			BaseClass.rejectAndResubmitCustomer(customerName,product,ConfigReader.get("buttonResubmit"),driver);
			
			WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'Button---btn_wrapper Button---default_direction')]/button[@type='button']/span/span[text()='Approve']"))).click();
			
			Thread.sleep(2000);
			System.out.println("TDR Customer Approved Successfully");
		}
		
		else
		{
			
		Thread.sleep(3000);
		
		WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
		btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Approve']"))).click();
		
		Thread.sleep(2000);
		System.out.println("TDR Customer Approved Successfully");
		}
	}
}
	
