package pageObjects;

import java.awt.AWTException;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import testBase.BaseClass;
import utilities.ConfigReader;

public class ClaimsPage extends BasePage
{

	public ClaimsPage(WebDriver driver) 
	{
		super(driver);
	}
	
	public void claimCreation(String propName,String pmsId,String utName,String initiatorComments) throws InterruptedException, AWTException
	{
		
		WebDriverWait login = new WebDriverWait(driver, Duration.ofSeconds(30));
		login.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@name='action']"))).click();
	
		WebDriverWait artPortalLink = new WebDriverWait(driver, Duration.ofSeconds(30));
		artPortalLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//div[text()='ART Operations Portal'])[1]"))).click();
		
		WebDriverWait gridIconMenu = new WebDriverWait(driver, Duration.ofSeconds(30));
		gridIconMenu.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='app']/div[@class='top-nav']/i"))).click();
		
		WebDriverWait claimDashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
		claimDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Claims']"))).click();
		
		Thread.sleep(5000);
		
		WebDriverWait createClaim = new WebDriverWait(driver, Duration.ofSeconds(70));
		createClaim.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='CREATE CLAIMS']"))).click();
		
		WebDriverWait drp_property_name = new WebDriverWait(driver, Duration.ofSeconds(70));
		drp_property_name.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='---Pick Property---']"))).click();
		
		WebDriverWait propertyName = new WebDriverWait(driver, Duration.ofSeconds(70));
		propertyName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+propName+"']"))).click();
		
		WebDriverWait drp_unit_name = new WebDriverWait(driver, Duration.ofSeconds(70));
		drp_unit_name.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='---Pick Unit---']"))).click();
		Thread.sleep(3000);
		drp_unit_name.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='---Pick Unit---']"))).click();
		
		WebDriverWait unitName = new WebDriverWait(driver, Duration.ofSeconds(70));
		unitName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+utName+"']"))).click();
		
		WebDriverWait drp_lease_id = new WebDriverWait(driver, Duration.ofSeconds(70));
		drp_lease_id.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='---Pick Lease---']"))).click();
		
		WebDriverWait leaseId = new WebDriverWait(driver, Duration.ofSeconds(70));
		leaseId.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+pmsId+"']"))).click();
		
		WebDriverWait fileUpload = new WebDriverWait(driver, Duration.ofSeconds(70));
		fileUpload.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[contains(@class,'Button---btn Button---default_direction Button---secondary Button---small Button---minimize_w')]"))).click();
		
		BaseClass.documentUpload();
		Thread.sleep(2000);
		
		WebDriverWait commentsField = new WebDriverWait(driver, Duration.ofSeconds(70));
		commentsField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Comments']/following::textarea"))).sendKeys(initiatorComments);
		
		WebDriverWait commentsValue = new WebDriverWait(driver, Duration.ofSeconds(70));
		String comments = commentsValue.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Comments']/following::textarea"))).getText();
		
		if(comments.equalsIgnoreCase(ConfigReader.get("buttonHold")))
		{
			BaseClass.holdAndReleaseClaim(utName,propName,ConfigReader.get("buttonRelease"),driver,false);
			
			WebDriverWait btnComplete = new WebDriverWait(driver, Duration.ofSeconds(70));
			btnComplete.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Complete']"))).click();
			
			System.out.println("TDR Claims Created Successfully");
		}
		else
		{
		Thread.sleep(5000);
		
		WebDriverWait btnComplete = new WebDriverWait(driver, Duration.ofSeconds(30));
		btnComplete.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Complete']"))).click();
		
		Thread.sleep(2000);
		
		System.out.println("TDR Claims Created Successfully");
		}
	}
	
	public void claimApproval(String unitName,String propertyName,String approverComments) throws InterruptedException, AWTException, IOException
	{
		
		WebDriverWait claimDashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
		claimDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Claims']"))).click();
		
		Thread.sleep(5000);
		
		WebDriverWait drp_unitName = new WebDriverWait(driver, Duration.ofSeconds(30));
		drp_unitName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[@data-placeholder='Any']/preceding-sibling::span[text()='Unit'])[1]"))).click();
		Thread.sleep(3000);
		
		WebDriverWait drp_unitName_search = new WebDriverWait(driver, Duration.ofSeconds(30));
		drp_unitName_search.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='Search']"))).sendKeys(unitName);
		Thread.sleep(3000);
		
		WebDriverWait drp_select_unitName = new WebDriverWait(driver, Duration.ofSeconds(30));
		drp_select_unitName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='"+unitName+"']"))).click();
		
		WebDriverWait viewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
		viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='"+unitName+"']/parent::td/parent::tr/td/div/p/a[text()='View']"))).click();
		
		Thread.sleep(2000);
		
		// Cast driver to JavascriptExecutor
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Scroll to the bottom of the page
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

		
		WebDriverWait commentsField = new WebDriverWait(driver, Duration.ofSeconds(70));
		commentsField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/following::textarea"))).sendKeys(approverComments);
		
		WebDriverWait commentsValue = new WebDriverWait(driver, Duration.ofSeconds(70));
		String comments = commentsValue.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/following::textarea"))).getText();
		
		if(comments.equalsIgnoreCase(ConfigReader.get("buttonHold")))
		{
			BaseClass.holdAndReleaseClaim(unitName,propertyName,ConfigReader.get("buttonRelease"),driver,true);
			
			WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Approve']/parent::span/parent::button"))).click();
			
			Thread.sleep(2000);
			System.out.println("TDR Claims Approved Successfully");
			
		}
		else if(comments.equalsIgnoreCase(ConfigReader.get("buttonReject")))
		{
			BaseClass.rejectAndResubmitClaim(unitName,ConfigReader.get("buttonResubmit"),driver);
			
			WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Approve']/parent::span/parent::button"))).click();
			Thread.sleep(2000);
			System.out.println("TDR Claims Approved Successfully");
		}
		else
		{
			Thread.sleep(2000);
			WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Approve']/parent::span/parent::button"))).click();
			Thread.sleep(2000);
			System.out.println("TDR Claims Approved Successfully");
		}
	}
}
