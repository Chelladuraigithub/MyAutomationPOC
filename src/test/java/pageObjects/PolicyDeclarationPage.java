package pageObjects;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import testBase.BaseClass;
import utilities.ConfigReader;

public class PolicyDeclarationPage extends BasePage
{

	public PolicyDeclarationPage(WebDriver driver) 
	{
		super(driver);
	}
	
	@FindBy(xpath="//button[@name='action']")
	WebElement login;
	
	@FindBy(xpath="(//div[text()='ART Operations Portal'])[1]")
	WebElement artPortalLink;
	
	public void policyDeclarationApproval(String policyNumber,String comments,String propName) throws InterruptedException, IOException
	{
		login.click();
		artPortalLink.click();
		
		WebDriverWait gridIcon = new WebDriverWait(driver, Duration.ofSeconds(30));
		gridIcon.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='app']/div[@class='top-nav']/i"))).click();
		
		WebDriverWait policyDeclarationDashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
		policyDeclarationDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Policy Declarations']"))).click();
		
		Thread.sleep(8000);
		
		WebDriverWait policyNumberSearch = new WebDriverWait(driver,Duration.ofSeconds(30));
		policyNumberSearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Policy Declaration Number---']"))).sendKeys(policyNumber);
		Thread.sleep(2000);
		
		WebDriverWait btnSearch = new WebDriverWait(driver, Duration.ofSeconds(30));
		btnSearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Policy Declaration Number---']/parent::div/parent::div/parent::div/parent::div/parent::div/following-sibling::div//button"))).click();
		
		Thread.sleep(5000);
		
		WebDriverWait viewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
		viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//td/div/p[text()='"+policyNumber+"']/ancestor::td/preceding-sibling::td/div/div/span/parent::div/ancestor::td/preceding-sibling::td/div/p/a[text()='View']"))).click();
		
		WebDriverWait commentField = new WebDriverWait(driver, Duration.ofSeconds(30));
		commentField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Comments']/following::textarea"))).sendKeys(comments);
		Thread.sleep(3000);
		
		WebDriverWait comment = new WebDriverWait(driver, Duration.ofSeconds(30));
		String getComments = comment.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Comments']/following::textarea"))).getText();
		
		if(getComments.equalsIgnoreCase(ConfigReader.get("buttonHold")))
		{
			BaseClass.holdAndReleasePolicyDeclaration(policyNumber,ConfigReader.get("buttonRelease"),driver,propName);
			Thread.sleep(2000);
			WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'Button---btn_wrapper Button---default_direction')]/button[@type='button']/span/span[text()='Approve']"))).click();
			Thread.sleep(2000);
			System.out.println("TDR Policy Approved Successfully");
		}
		else if(getComments.equalsIgnoreCase(ConfigReader.get("buttonReject")))
		{
			BaseClass.rejectAndResubmitPolicyDeclaration(policyNumber,ConfigReader.get("buttonResubmit"),driver);
			Thread.sleep(2000);
			WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'Button---btn_wrapper Button---default_direction')]/button[@type='button']/span/span[text()='Approve']"))).click();
			Thread.sleep(2000);
			System.out.println("TDR Policy Approved Successfully");
		}
		else
		{
			
		Thread.sleep(4000);
		
		WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
		btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Approve']"))).click();
		
		Thread.sleep(2000);
		
		System.out.println("TDR Policy Approved Successfully");
		}
	}
}
