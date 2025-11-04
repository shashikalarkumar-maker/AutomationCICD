package course.pageobjects;

import java.util.List;
import java.util.zip.CheckedOutputStream;

import javax.security.auth.callback.ConfirmationCallback;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import course.abstractComponents.abstractComponents;

public class OrderPage extends abstractComponents {
	
	WebDriver driver;
	public OrderPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//WebElement userEmail=driver.findElement(By.id("userEmail"));

	//page factory
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> productNames;

	
	
	public boolean verifyOrderDisplay(String productname) {
		
		
		boolean match=productNames.stream().anyMatch(product->product.getText().equalsIgnoreCase(productname));
		return match;
	}


}
