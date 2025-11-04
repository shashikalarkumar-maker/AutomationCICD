package course.pageobjects;

import java.util.List;
import java.util.zip.CheckedOutputStream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import course.abstractComponents.abstractComponents;

public class ConfirmtionPage extends abstractComponents {
	
	WebDriver driver;
	public ConfirmtionPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//WebElement userEmail=driver.findElement(By.id("userEmail"));


	
	
	@FindBy(css=".hero-primary")
	WebElement ThankuText;
	


	
	public String validateThanuText()
	{
		String confirmMessage=ThankuText.getText();
		return confirmMessage;
	}
}
