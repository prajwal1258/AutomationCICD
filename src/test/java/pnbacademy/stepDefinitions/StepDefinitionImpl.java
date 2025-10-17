package pnbacademy.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pnbacademy.TestComponents.BaseTest;
import pnbacademy.pageobjects.CartPage;
import pnbacademy.pageobjects.CheckOutPage;
import pnbacademy.pageobjects.ConfirmationPage;
import pnbacademy.pageobjects.LandingPage;
import pnbacademy.pageobjects.ProductCatalogue;

public class StepDefinitionImpl extends BaseTest {
	public LandingPage landingpage;
	public ProductCatalogue productcatalogue;
	public CartPage cartpage;
	public CheckOutPage checkoutPage;
	public ConfirmationPage confirmationPage;
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {
		landingpage=launchApplication();
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void Logged_in_with_username_and_password(String username,String password){
		productcatalogue=landingpage.loginApp(username,password);
	}
	
	@When("^I add product (.+) to Cart$")
	public void I_add_product_to_Cart(String productName) throws InterruptedException {
		List<WebElement> products=productcatalogue.getProductList();
		productcatalogue.addproductTocart(productName);
	}
	 
	@When("^checkout (.+) and submit the order$")
	public void checkout_and_submit_the_order(String productName) throws InterruptedException {
		cartpage=productcatalogue.goToCartPage();
		boolean match = cartpage.VerifyCartProducts(productName);
		Assert.assertTrue(match);
		checkoutPage=cartpage.goToCheckOut();
		checkoutPage.fillCheckoutDetails("India");
		confirmationPage=checkoutPage.submitOrder();
	}
	  
	@Then("{string} message is displayed on Confirmation Page")
	public void message_is_displayed_on_Confirmation_Page(String string) {
		String Confirm_message = confirmationPage.getConfirmationMsg();
		Assert.assertTrue(Confirm_message.equalsIgnoreCase(string));
		driver.close();
	}
	
	@Then("{string} message displayed")
	public void message_displayed(String expectedMessage) {
		Assert.assertEquals(expectedMessage, landingpage.getErrorMsg()); 
		driver.close();
	}
}
