package course.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import course.abstractComponents.abstractComponents;

public class ProductCatalog extends abstractComponents {

	WebDriver driver;

	public ProductCatalog(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

//		List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));

	// page factory
	@FindBy(css = ".mb-3")
	List<WebElement> products;

	@FindBy(css = ".ng-animating")
	WebElement spinner;

	
	
	
	
	
	

	By productBy = By.cssSelector(".mb-3");
	By addtoCart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");


	public List<WebElement> productList() {
		waitForElementToAppear(productBy);
		return products;

	}

	public WebElement getProductName(String productName) {
		WebElement prod = productList().stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst()
				.orElse(null);
		return prod;

	}

	public void addProductTocart(String productName) {

		WebElement prod = getProductName(productName);
		prod.findElement(addtoCart).click();
		waitForElementToAppear(toastMessage);
		waitforElementtoDisappear(spinner);

	}



	
	

}
