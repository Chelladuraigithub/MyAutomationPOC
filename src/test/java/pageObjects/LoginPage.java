package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage
{
	public LoginPage(WebDriver driver) 
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='username']")
	WebElement username;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement password;
	
	@FindBy(xpath="//button[@name='action']")
	WebElement login;
	
		
	public void sendUsername(String user)
	{
		username.sendKeys(user);
	}
	
	public void sendPassword(String pwd)
	{
		password.sendKeys(pwd);
	}
	
	public void login(String url) throws InterruptedException
	{
		login.click();
		Thread.sleep(3000);
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get(url);
		WebDriverWait gridIcon = new WebDriverWait(driver, Duration.ofSeconds(30));
		gridIcon.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//span[@class='IconWidget---medium IconWidget---inDarkBackground']//*)[1]/parent::span"))).click();
	}
	
}
