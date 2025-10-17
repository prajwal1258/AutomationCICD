package pnbacademy.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import pnbacademy.TestComponents.BaseTest;
import pnbacademy.TestComponents.Retry;
import pnbacademy.pageobjects.CartPage;
import pnbacademy.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {

	@Test(groups= {"ErrorHandling"}, retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException, InterruptedException{
		// TODO Auto-generated method stub
		String productName="ZARA COAT 3";
		String Country="India";
		landingpage.loginApp("prajwalbodhale@gmail.com", "Prajwal@123");
//		System.out.println(landingpage.getErrorMsg());
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMsg()); 
		
	}
	
	@Test
	public void productErrorValidation() throws InterruptedException {
		String productName="ZARA COAT 3";
		ProductCatalogue productcatalogue=landingpage.loginApp("prajwalbodhale2@gmail.com", "Prajwal@123");
		List<WebElement> products=productcatalogue.getProductList();
		productcatalogue.addproductTocart(productName);
		CartPage cartpage=productcatalogue.goToCartPage();
//		CartPage cartpage =new CartPage(driver);
		boolean match = cartpage.VerifyCartProducts("ZARA COAT 33");
		Assert.assertFalse(match);
		
	}

}
