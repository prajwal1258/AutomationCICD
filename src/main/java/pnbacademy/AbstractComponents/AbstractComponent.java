package pnbacademy.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pnbacademy.pageobjects.CartPage;
import pnbacademy.pageobjects.OrderPage;

public class AbstractComponent {
	WebDriver driver;
	public AbstractComponent(WebDriver driver) {
		this.driver=driver;
	}

	public void visibilityAppear(By FindBy) {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
		w.until(ExpectedConditions.visibilityOfElementLocated(FindBy));
	}
	
	public void visibilityAppear(WebElement FindBy) {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
		w.until(ExpectedConditions.visibilityOf(FindBy));
	}
	
	public void invisibilityofelementAppear(WebElement element) {
		//4 secs -Application
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
		w.until(ExpectedConditions.invisibilityOf(element));
	}
	@FindBy(css="[routerlink*='cart']")
	WebElement cartHeader;
	public CartPage goToCartPage() {
		cartHeader.click();
		CartPage cartpage =new CartPage(driver);
		return cartpage;
	}
	
	@FindBy(css="[routerlink='/dashboard/myorders']")
	WebElement ordersHistory;
//	@FindBy(css="[class*='ng-star-inserted']")
//	WebElement element;
	public OrderPage goToOrderHistoryPage() throws InterruptedException {
		
		Thread.sleep(2000);
		ordersHistory.click();
		OrderPage orderspage = new OrderPage(driver);
		return orderspage;
	}
}
