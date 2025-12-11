package pageObjects;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import testBase.BaseClass;
import utilities.ConfigReader;

public class InvoicesPage extends BasePage
{

	public InvoicesPage(WebDriver driver) 
	{
		super(driver);
	}
	
	public void invoiceCreation(String customerName,String propertyName,String searchKey,String amount,String invDate,String initiatorComments) throws InterruptedException, AWTException
	{
		WebDriverWait invoiceDashboard = new WebDriverWait(driver, Duration.ofSeconds(10));
		invoiceDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Invoices']"))).click();
		
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
		
		WebDriverWait createInvoice = new WebDriverWait(driver, Duration.ofSeconds(10));
		createInvoice.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Create Invoice']/parent::span/parent::button/parent::div"))).click();
		
		WebDriverWait drp_customer = new WebDriverWait(driver, Duration.ofSeconds(10));
		drp_customer.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='--Please select the customer--']"))).click();
		
		WebDriverWait searchCustomer = new WebDriverWait(driver, Duration.ofSeconds(10));
		searchCustomer.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='Search']"))).sendKeys(searchKey);
		
		WebDriverWait selectCustomer = new WebDriverWait(driver, Duration.ofSeconds(10));
		selectCustomer.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+customerName+"']"))).click();
		
		WebDriverWait drp_property = new WebDriverWait(driver, Duration.ofSeconds(10));
		drp_property.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='--Please select the Property--']"))).click();
		Thread.sleep(3000);
		drp_property.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='--Please select the Property--']"))).click();
		
		WebDriverWait selectProperty = new WebDriverWait(driver, Duration.ofSeconds(10));
		selectProperty.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+propertyName+"']"))).click();
		
		WebDriverWait invoiceAmount = new WebDriverWait(driver, Duration.ofSeconds(10));
		invoiceAmount.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Invoice Amount($)']/parent::div/following-sibling::div/div/input"))).sendKeys(amount);
		
		WebDriverWait invoiceDate = new WebDriverWait(driver, Duration.ofSeconds(10));
		invoiceDate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Invoice Date']/parent::div/following-sibling::div/div/input"))).sendKeys(invDate);
		
		WebDriverWait fileUpload = new WebDriverWait(driver, Duration.ofSeconds(10));
		fileUpload.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[contains(@class,'Button---btn Button---default_direction Button---secondary Button---small Button---minimize_w')]"))).click();
		
		StringSelection filePath = new StringSelection("C:\\Users\\u473608\\Downloads\\dummy.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePath, null);
		Thread.sleep(3000);
		Robot robot = new Robot();
		robot.delay(500);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.delay(500);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyPress(KeyEvent.VK_ENTER);
		
		Thread.sleep(2000);
		
		WebDriverWait commentsField = new WebDriverWait(driver, Duration.ofSeconds(70));
		commentsField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(text(),'Comments')]/preceding-sibling::div//textarea"))).sendKeys(initiatorComments);
		
		WebDriverWait commentsText = new WebDriverWait(driver, Duration.ofSeconds(70));
		String comment = commentsText.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(text(),'Comments')]/preceding-sibling::div//textarea"))).getText();
		
		if(comment.equalsIgnoreCase(ConfigReader.get("buttonHold")))
		{
			BaseClass.holdAndReleaseInvoice(amount,propertyName,ConfigReader.get("buttonRelease"),driver,false);
			Thread.sleep(2000);
			WebDriverWait btnCreate = new WebDriverWait(driver, Duration.ofSeconds(70));
			btnCreate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Create']"))).click();
			Thread.sleep(2000);
			System.out.println("TDR Invoices Created Successfully");
		}
		else
		{
			Thread.sleep(8000);
			WebDriverWait btnCreate = new WebDriverWait(driver, Duration.ofSeconds(70));
			btnCreate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Create']"))).click();
			Thread.sleep(2000);
			System.out.println("TDR Invoices Created Successfully");
		}
	}
	
	public void invoiceApproval(String amount,String invoiceAmount,String propName,String approverComments) throws InterruptedException, IOException
	{
		
		WebDriverWait login = new WebDriverWait(driver, Duration.ofSeconds(30));
		login.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@name='action']"))).click();
		
		WebDriverWait artPortalLink = new WebDriverWait(driver, Duration.ofSeconds(30));
		artPortalLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//div[text()='ART Operations Portal'])[1]"))).click();
		
		WebDriverWait gridIcon = new WebDriverWait(driver, Duration.ofSeconds(30));
		gridIcon.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='app']/div[@class='top-nav']/i"))).click();
		
		WebDriverWait invoicesDashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
		invoicesDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Invoices']"))).click();
		
		Thread.sleep(6000);
		
		WebDriverWait drp_property = new WebDriverWait(driver, Duration.ofSeconds(70));
		drp_property.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//input[@placeholder='---Search Invoice ID--']/following::span[text()='Search']/following::span[@data-placeholder='Any'])[1]"))).click();
		
		WebDriverWait select_property = new WebDriverWait(driver, Duration.ofSeconds(30));
		select_property.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='"+propName+"']"))).click();
		
		WebDriverWait viewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
		viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='"+invoiceAmount+"']/parent::td/preceding-sibling::td/p[text()='"+propName+"']/parent::td/preceding-sibling::td//a[text()='View']"))).click();
		
		WebDriverWait commentsField = new WebDriverWait(driver, Duration.ofSeconds(70));
		commentsField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Comments are required in order to either hold or reject an Invoice']/preceding-sibling::div/textarea"))).sendKeys(approverComments);
		
		WebDriverWait commentsText = new WebDriverWait(driver, Duration.ofSeconds(70));
		String comment = commentsText.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Comments are required in order to either hold or reject an Invoice']/preceding-sibling::div/textarea"))).getText();
		
		if(comment.equalsIgnoreCase(ConfigReader.get("buttonHold")))
		{
			BaseClass.holdAndReleaseInvoice(amount,propName,ConfigReader.get("buttonRelease"), driver,true);
			
			WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Approve']"))).click();
			Thread.sleep(2000);
			System.out.println("TDR Invoices Approved Successfully");
		}
		else if(comment.equalsIgnoreCase(ConfigReader.get("buttonReject")))
		{
			BaseClass.rejectAndResubmitInvoice(invoiceAmount,propName,ConfigReader.get("buttonResubmit"),driver);
			
			WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Approve']"))).click();
			Thread.sleep(2000);
			System.out.println("TDR Invoices Approved Successfully");
		}
		else
		{
			Thread.sleep(5000);
			WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Approve']"))).click();
			Thread.sleep(2000);
			System.out.println("TDR Invoices Approved Successfully");
		}
	}
}
