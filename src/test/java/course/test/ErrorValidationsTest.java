package course.test;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import course.TestComponents.BaseTest;
import course.TestComponents.Retry;
import course.pageobjects.CartPage;
import course.pageobjects.Checkout;
import course.pageobjects.ConfirmtionPage;
import course.pageobjects.LoginPage;
import course.pageobjects.ProductCatalog;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ErrorValidationsTest extends BaseTest {

	@Test(groups= {"ErrorHandling"}, retryAnalyzer = Retry.class)

	public void LoginErrorValidation() throws InterruptedException, IOException {

		String productname = "ZARA COAT 3";
		ProductCatalog productcatalog = new ProductCatalog(driver);
		loginpage.loginApplication("shashikalalr@gmail.com", "Shashi@123222");

		Assert.assertEquals("Incorrect email test or password.", loginpage.getErrorText());
		
	}
	
	@Test
	public void productErrorValidation()
	{
		String productname = "ZARA COAT 3";
		ProductCatalog productcatalog = new ProductCatalog(driver);
		loginpage.loginApplication("shashikalalr@gmail.com", "Shashi@123");
		List<WebElement> products = productcatalog.productList();
		productcatalog.addProductTocart(productname);
		productcatalog.goTocartpage();
		CartPage cartpage = new CartPage(driver);
		boolean match = cartpage.validateCartOptions("ZARA COAT 322");
		Assert.assertFalse(match);
		

		
		
	}
	
	
}
