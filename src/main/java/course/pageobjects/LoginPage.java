package course.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import course.abstractComponents.abstractComponents;

public class LoginPage extends abstractComponents {
	
	WebDriver driver;
	public LoginPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//WebElement userEmail=driver.findElement(By.id("userEmail"));

	//page factory
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	
	@FindBy(id="userPassword")
	WebElement Password;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	public void loginApplication(String email,String password)
	{
		userEmail.sendKeys(email);
		Password.sendKeys(password);
		submit.click();
		
	}
	
	public void gotourl()
	{
		driver.get("https://rahulshettyacademy.com/client");

	}
	
	public String getErrorText() {
		waitForWebElementElementToAppear(errorMessage);
		 return errorMessage.getText();
	
	}
}
