package pnbacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pnbacademy.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		super(driver);
		//initialization
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
//	WebElement usr_email=driver.findElement(By.id("userEmail"));
	//PageFactory
	@FindBy(id="userEmail")
	WebElement usremail;
	
	@FindBy(id="userPassword")
	WebElement usrpassword;
	
	@FindBy(css="[value='Login']")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMsg;
	
	
	//div[@class='ng-tns-c4-195 ng-star-inserted ng-trigger ng-trigger-flyInOut ngx-toastr toast-error']
	
	public ProductCatalogue loginApp(String email,String password) {
		usremail.sendKeys(email);
		usrpassword.sendKeys(password);
		submit.click();
		ProductCatalogue productcatalogue=new ProductCatalogue(driver);
		return productcatalogue;
	}
	public String getErrorMsg() {
		visibilityAppear(errorMsg);
		return errorMsg.getText();
	}
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/");
	}
}
