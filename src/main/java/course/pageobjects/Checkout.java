package course.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import course.abstractComponents.abstractComponents;

public class Checkout extends abstractComponents {
	
	WebDriver driver;
	public Checkout(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//WebElement userEmail=driver.findElement(By.id("userEmail"));

	
	@FindBy(xpath="(//input[@class='input txt text-validated'])[2]")
	WebElement countryTextField;
	
	@FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
	WebElement countryName;
	
	@FindBy(css=".action__submit")
	WebElement plcaeOrderButton;
	
	@FindBy(css=".hero-primary")
	WebElement ThankuText;
	
	By countryResult=By.cssSelector(".ta-results");
	
	public void checkout(String countryNamepart) throws InterruptedException
	{
		
		Actions act=new Actions(driver);
		act.sendKeys(countryTextField, countryNamepart).build().perform();
		waitForElementToAppear(countryResult);
		
		countryName.click();
		JavascriptExecutor js=  (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000)");
		Thread.sleep(5000);
		
	}
	
	public ConfirmtionPage ClickOnplaceOrder()
	{
		plcaeOrderButton.click();
		ConfirmtionPage confrimationpage= new ConfirmtionPage(driver);
		return confrimationpage;
		
		
	}
	

}
