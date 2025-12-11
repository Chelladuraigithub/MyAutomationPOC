package pageObjects;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import testBase.BaseClass;
import utilities.ConfigReader;

public class ProductPage extends BasePage
{
	public ProductPage(WebDriver driver) 
	{
		super(driver);
	}
	
	String extractedText;
	
	public void productCreation(String prodType, String name,String ver,String instr,String secName,String comments) throws InterruptedException
	{
		WebDriverWait productsDashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
		productsDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Products']"))).click();
		
		WebDriverWait productInitiation = new WebDriverWait(driver, Duration.ofSeconds(30));
		productInitiation.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Product Configuration']"))).click();
		
		WebDriverWait drp_select = new WebDriverWait(driver, Duration.ofSeconds(30));
		drp_select.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='---Select Product Type---']"))).click();
		
		WebDriverWait productType = new WebDriverWait(driver, Duration.ofSeconds(30));
		productType.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='"+prodType+"']"))).click();
		
		WebDriverWait productName = new WebDriverWait(driver, Duration.ofSeconds(30));
		productName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Enter Product Name here---']"))).sendKeys(name);
		
		WebDriverWait version = new WebDriverWait(driver, Duration.ofSeconds(30));
		version.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Enter Product Version here---']"))).sendKeys(ver);
		
		WebDriverWait instruction = new WebDriverWait(driver, Duration.ofSeconds(30));
		instruction.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//textarea[@role='textbox']"))).sendKeys(instr);
		
		WebDriverWait commentField = new WebDriverWait(driver, Duration.ofSeconds(30));
		commentField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='FieldLayout---input_below']/div[contains(@class,'ParagraphWidget---container')]/following::textarea"))).sendKeys(comments);
		Thread.sleep(3000);
		
		WebDriverWait comment = new WebDriverWait(driver, Duration.ofSeconds(30));
		String getComments = comment.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='FieldLayout---input_below']/div[contains(@class,'ParagraphWidget---container')]/following::textarea"))).getText();
		
		if(getComments.equalsIgnoreCase(ConfigReader.get("buttonHold")))
		{
			BaseClass.holdAndReleaseProduct(name,ConfigReader.get("buttonRelease"), driver,false);
		}
		
		WebDriverWait commentClick = new WebDriverWait(driver, Duration.ofSeconds(30));
		commentClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='FieldLayout---input_below']/div[contains(@class,'ParagraphWidget---container')]/following::textarea"))).click();
		
		WebDriverWait btnNextFirstClick = new WebDriverWait(driver, Duration.ofSeconds(30));
		btnNextFirstClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Next']"))).click();
		
		WebDriverWait sectionName = new WebDriverWait(driver, Duration.ofSeconds(30));
		sectionName.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='FieldLayout---input_column']/div/input[@class='TextInput---text TextInput---align_start']"))).sendKeys(secName);
		
		WebDriverWait btnNextSecondClick = new WebDriverWait(driver, Duration.ofSeconds(30));
		btnNextSecondClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Next']"))).click();
		
		WebDriverWait btnNextThirdClick = new WebDriverWait(driver, Duration.ofSeconds(30));
		btnNextThirdClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Next']"))).click();
		
		WebDriverWait btnNextFourthClick = new WebDriverWait(driver, Duration.ofSeconds(30));
		btnNextFourthClick.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Next']"))).click();
		
		WebDriverWait btnCreate = new WebDriverWait(driver, Duration.ofSeconds(30));
		btnCreate.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='button']/span/span[text()='Create']"))).click();
		
		WebDriverWait confDialogBox = new WebDriverWait(driver, Duration.ofSeconds(30));
		confDialogBox.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='Button---btn_wrapper Button---minimize_width Button---default_direction appian-context-first-in-list appian-context-last-in-list Button---in_align_end Button---inModalDialogLayout Button---pointer_events']/button[@class='Button---btn Button---default_direction Button---small Button---minimize_width appian-context-first-in-list appian-context-last-in-list Button---inModalDialogLayout Button---icon_only Button---no_label Button---icon_start']"))).click();
		
		System.out.println("TDR Product Created Successfully");
	}
	
	public void productApprovalTDR(String product,String comments) throws InterruptedException, IOException
	{
		WebDriverWait productsDashboard = new WebDriverWait(driver, Duration.ofSeconds(30));
		productsDashboard.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//strong[text()='Products']"))).click();
		
		WebDriverWait searchProduct = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement productInfo = searchProduct.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='---Search Product---']")));
		productInfo.sendKeys(product);
		
		WebDriverWait btnSearch = new WebDriverWait(driver, Duration.ofSeconds(30));
		btnSearch.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Search']"))).click();
		
		WebDriverWait viewLink = new WebDriverWait(driver, Duration.ofSeconds(30));
		viewLink.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[text()='"+product+"']/ancestor::td/preceding-sibling::td//a[text()='View']"))).click();
		
		WebDriverWait commentField = new WebDriverWait(driver, Duration.ofSeconds(30));
		commentField.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/parent::div/following-sibling::div//textarea"))).sendKeys(comments);
		Thread.sleep(3000);
		
		WebDriverWait comment = new WebDriverWait(driver, Duration.ofSeconds(30));
		String getComments = comment.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Comments']/parent::div/following-sibling::div//textarea"))).getText();
		
		if(getComments.equalsIgnoreCase(ConfigReader.get("buttonHold")))
		{
			BaseClass.holdAndReleaseProduct(product,ConfigReader.get("buttonRelease"),driver,true);
			
			WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'Button---btn_wrapper Button---default_direction')]/button[@type='button']/span/span[text()='Approve']"))).click();
			Thread.sleep(2000);
			System.out.println("TDR Product Approved Successfully");
		}
		else if(getComments.equalsIgnoreCase(ConfigReader.get("buttonReject")))
		{
			BaseClass.rejectAndResubmitProduct(product,ConfigReader.get("buttonResubmit"),driver);
			Thread.sleep(2000);
			WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'Button---btn_wrapper Button---default_direction')]/button[@type='button']/span/span[text()='Approve']"))).click();
			Thread.sleep(2000);
			System.out.println("TDR Product Approved Successfully");
		}
		else
		{
			Thread.sleep(3000);
			WebDriverWait btnApprove = new WebDriverWait(driver, Duration.ofSeconds(30));
			btnApprove.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'Button---btn_wrapper Button---default_direction')]/button[@type='button']/span/span[text()='Approve']"))).click();
			Thread.sleep(2000);
			System.out.println("TDR Product Approved Successfully");
		}
		
	}
}
