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

public class CartPage extends abstractComponents {
	
	WebDriver driver;
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//WebElement userEmail=driver.findElement(By.id("userEmail"));

	//page factory
	@FindBy(css=".cartSection h3")
	List<WebElement> cartProducts;
	
	@FindBy(css=".totalRow button")
	WebElement checkoutButton;
	
	
	public boolean validateCartOptions(String productname) {
		
		boolean match=cartProducts.stream().anyMatch(cartroduct->cartroduct.getText().equalsIgnoreCase(productname));
		return match;
	}
	
	
	public Checkout goToCheckout()
	{
		checkoutButton.click();
		Checkout checkout=new Checkout(driver);
		return checkout;
	}

}
