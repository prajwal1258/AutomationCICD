package pnbacademy.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pnbacademy.TestComponents.BaseTest;
import pnbacademy.pageobjects.CartPage;
import pnbacademy.pageobjects.CheckOutPage;
import pnbacademy.pageobjects.ConfirmationPage;
import pnbacademy.pageobjects.OrderPage;
import pnbacademy.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {
	String productName="ZARA COAT 3";
	@Test(dataProvider="getData" ,groups="Purchase")
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException{
		
		ProductCatalogue productcatalogue=landingpage.loginApp(input.get("email"), input.get("Password"));
		
//		ProductCatalogue productcatalogue=new ProductCatalogue(driver);
		List<WebElement> products=productcatalogue.getProductList();
		
		productcatalogue.addproductTocart(input.get("product"));
		CartPage cartpage=productcatalogue.goToCartPage();
//		CartPage cartpage =new CartPage(driver);
		boolean match = cartpage.VerifyCartProducts(input.get("product"));
		Assert.assertTrue(match);
		CheckOutPage checkoutPage=cartpage.goToCheckOut();
		checkoutPage.fillCheckoutDetails("India");
		ConfirmationPage confirmationPage=checkoutPage.submitOrder();
		String Confirm_message = confirmationPage.getConfirmationMsg();
		Assert.assertTrue(Confirm_message.equalsIgnoreCase("Thankyou for the order."));
		
	}
	@Test(dependsOnMethods= {"submitOrder"})
	
	//verify order history by checking product
	public void OrderHistoryTest() throws InterruptedException
	{
		ProductCatalogue productcatalogue=landingpage.loginApp("prajwalbodhale2@gmail.com", "Prajwal@123");
		OrderPage orderspage=productcatalogue.goToOrderHistoryPage();
		orderspage.VerifyOrderDisplay(productName);
		Assert.assertTrue(orderspage.VerifyOrderDisplay(productName));
	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException {

		List<HashMap<String,String>> data=getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//pnbacademy//data//PurchaseOrder.json");
		return new Object[][] { {data.get(0)},{data.get(1)} };
	}
	
	
//	@DataProvider
//	public Object[][] getData() throws IOException {
//	
//		HashMap<String,String> map = new HashMap<String,String>();
//		map.put("email", "prajwalbodhale2@gmail.com");
//		map.put("Password", "Prajwal@123");
//		map.put("product", "ZARA COAT 3");
//		HashMap<String,String> map1 = new HashMap<String,String>();
//		map1.put("email", "bodhaleprajwal@gmail.com");
//		map1.put("Password", "Prajwal@123");
//		map1.put("product", "IPHONE 13 PRO");
//		return new Object[][] { {map},{map1} };
//	}

}


//@DataProvider
//public Object[][] getData() throws IOException {
//
//	HashMap<String,String> map = new HashMap<String,String>();
//	map.put("email", "prajwalbodhale2@gmail.com");
//	map.put("Password", "Prajwal@123");
//	map.put("product", "ZARA COAT 3");
//	HashMap<String,String> map1 = new HashMap<String,String>();
//	map1.put("email", "bodhaleprajwal@gmail.com");
//	map1.put("Password", "Prajwal@123");
//	map1.put("product", "IPHONE 13 PRO");
//	return new Object[][] { {map},{map1} };
//}


//by adding public void submitOrder(String email,String Password,String productName)
//return new Object[][] { {"prajwalbodhale2@gmail.com","Prajwal@123","ZARA COAT 3"},{"bodhaleprajwal@gmail.com","Prajwal@123","IPHONE 13 PRO"} };

