package course.test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import course.TestComponents.BaseTest;
import course.pageobjects.CartPage;
import course.pageobjects.Checkout;
import course.pageobjects.ConfirmtionPage;
import course.pageobjects.LoginPage;
import course.pageobjects.OrderPage;
import course.pageobjects.ProductCatalog;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest {

	String productname = "ZARA COAT 3";

	@Test(dataProvider="getData", groups= {"Purchase"})

	public void submitOrder(HashMap<String,String> input) throws InterruptedException, IOException {

		String thankUtext = "Thankyou for the order.";
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		ProductCatalog productcatalog = new ProductCatalog(driver);
		loginpage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> products = productcatalog.productList();
		productcatalog.addProductTocart(input.get("product"));
		productcatalog.goTocartpage();
		CartPage cartpage = new CartPage(driver);
		boolean match = cartpage.validateCartOptions(input.get("product"));
		Assert.assertTrue(match);
		Checkout checkout = cartpage.goToCheckout();
		checkout.checkout("ind");
		ConfirmtionPage confirmationpage = checkout.ClickOnplaceOrder();

		String thankUTextActual = confirmationpage.validateThanuText();

		Assert.assertTrue(thankUtext.equalsIgnoreCase(thankUTextActual));

	}

	// To verify Zara coat3 is disaplying in order page
	@Test(dependsOnMethods = { "submitOrder" })
	public void orderHistory() {
		loginpage.loginApplication("shashikalalr@gmail.com", "Shashi@123");
		OrderPage orderpage = loginpage.goToOrderspage();
		Assert.assertTrue(orderpage.verifyOrderDisplay(productname));
		

	}
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		
//		HashMap<String,String> map=new HashMap<String,String>();
//		map.put("email", "shashikalalr@gmail.com");
//		map.put("password", "Shashi@123");
//		map.put("product", "ZARA COAT 3");
//		
//		HashMap<String,String> map1=new HashMap<String,String>();
//		map1.put("email", "shashikalalr1@gmail.com");
//		map1.put("password", "Shashi@1234");
//		map1.put("product", "ADIDAS ORIGINAL");
		
		List<HashMap<String,String>> data=getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\course\\data\\PurchaseOrder.json");
		
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}

}
