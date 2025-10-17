package pnbacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import pnbacademy.AbstractComponents.AbstractComponent;

public class CheckOutPage extends AbstractComponent {
	WebDriver driver;
	
	public CheckOutPage(WebDriver driver) {
		super(driver);
		//initialization
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css="input[placeholder='Select Country']")
	WebElement country;
	
	@FindBy(css=".ta-results button:nth-child(3)")
	WebElement selectcountry;
	
	@FindBy(css=".btnn")
	WebElement placebutton;
	
	
//	@FindBy(css=".ta-results")
//	WebElement vbutton;
	By ButtonBy=By.cssSelector(".ta-results");
	By OrderplaceBy=By.cssSelector(".btnn");
	public void fillCheckoutDetails(String preferredCountry) {
		country.sendKeys(preferredCountry);
		visibilityAppear(ButtonBy);
		selectcountry.click();
		
	}
	
	public ConfirmationPage submitOrder() {
		visibilityAppear(OrderplaceBy);
		placebutton.click();
		return new ConfirmationPage(driver);
	}
	
//	driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("Ind");
//	w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
//	List<WebElement> countries = driver.findElements(By.cssSelector(".ta-results button"));
//	countries.stream().filter(C->C.getText().equals(Country)).findFirst().orElse(null);
//	driver.findElement(By.cssSelector(".ta-results button:nth-child(3)")).click();
//	w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".btnn")));
//	driver.findElement(By.cssSelector(".btnn")).click();
}
