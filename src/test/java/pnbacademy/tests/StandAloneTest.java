package pnbacademy.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import pnbacademy.pageobjects.LandingPage;

public class StandAloneTest {
	//New comments are added here
	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		String productName="ZARA COAT 3";
		String Country="India";
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client/");
		LandingPage l = new LandingPage(driver);
		
		driver.findElement(By.id("userEmail")).sendKeys("prajwalbodhale2@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Prajwal@123");
		driver.findElement(By.cssSelector("[value='Login']")).click();
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List<WebElement> products = driver.findElements(By.cssSelector(".col-lg-4"));
		WebElement prod = products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
//		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-body button:last-of-type")));
		Thread.sleep(2000);
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		w.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		List<WebElement> cartproducts = driver.findElements(By.cssSelector(".cartSection h3"));
		boolean match = cartproducts.stream().anyMatch(cartproduct->cartproduct.getText().equals(productName));
		Assert.assertTrue(match);
		driver.findElement(By.cssSelector(".totalRow button")).click();
		driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("Ind");
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
//		List<WebElement> countries = driver.findElements(By.cssSelector(".ta-results button"));
//		countries.stream().filter(C->C.getText().equals(Country)).findFirst().orElse(null);
		driver.findElement(By.cssSelector(".ta-results button:nth-child(3)")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".btnn")));
		driver.findElement(By.cssSelector(".btnn")).click();
		String Confirm_message = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(Confirm_message.equalsIgnoreCase("Thankyou for the order."));
		driver.close();
	}

}
