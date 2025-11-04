package course.abstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import course.pageobjects.OrderPage;

public class abstractComponents {
	
	
	
 WebDriver driver;

	public abstractComponents(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	
}
	
	@FindBy(css = "button[routerlink*='cart']")
	WebElement cartIcon;
	
	@FindBy(css = "[routerlink*='myorders']")
	WebElement orderHeader;
	
	


	public void waitForElementToAppear(By findBy)
	{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));

	}
	
	public void waitForWebElementElementToAppear(WebElement findBy)
	{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOf(findBy));

	}
	
	public void waitforElementtoDisappear(WebElement ele)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));

		wait.until(ExpectedConditions.invisibilityOf(ele));

	}
	
	
	
	public void goTocartpage()
	{
		cartIcon.click();
	}
	
	
	public OrderPage goToOrderspage()
	{
		orderHeader.click();
		OrderPage orderpage=new OrderPage(driver);
		return orderpage;
	}
	

}
