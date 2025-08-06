package rahulshettyacademy.Tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.TakesScreenshot;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class StandAloneTestFramework extends BaseTest {
	String productName = "ZARA COAT 3";
	@Test(dataProvider = "getdata" , groups= {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException
	{
		
//		LandingPage landingPage =launchApplication();
//		WebDriverManager.chromedriver().setup();
//		WebDriver driver = new ChromeDriver();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
//		LandingPage landingPage = new LandingPage(driver);
//		landingPage.goTo();
		ProductCatalogue productcatalogue=landingPage.loginApplication(input.get("email"), input.get("password"));
//		ProductCatalogue productcatalogue = new ProductCatalogue(driver);
		List<WebElement> products = productcatalogue.getProductList();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		productcatalogue.addProductToCart(input.get("productName"));
		
		System.out.println("the produt has been added");
		
		CartPage cartpage = productcatalogue.goToCartPage();
		
//		CartPage cartpage = new CartPage(driver);
//      New changes added
		Boolean match =cartpage.verifyProductDisplay(input.get("productName"));
		
		Assert.assertTrue(match);
		
		CheckoutPage checkOutPage =cartpage.goToCheckout();
		checkOutPage.selectCountry("India");
		ConfirmationPage confirmationPage = checkOutPage.submitOrder();
		String confirmMessage = confirmationPage.getVerifyConfirmationMessage();
		System.out.println(confirmMessage);
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
		
	
		
	}
	
	//To verify ZARA COAT 3 is diplaying in orders page
	
	@Test (dependsOnMethods= {"submitOrder"})
	public void OrderHistoryTest()
	{
		ProductCatalogue productcatalogue=landingPage.loginApplication("abcd@rty.com", "Password@7890");
		OrderPage ordersPage =productcatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.verifyOrderDisplay(productName));
	}
	


	@DataProvider
	public Object[][] getdata() throws IOException
	{

		
		List<HashMap<String,String>>data =getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//rahulshettyacademy//data//PurchaseOrder.json");
		return new Object[][] { {data.get(0)} , {data.get(1)} };
	}
	
	//method 1 to pass data through multi dimension array
//	@DataProvider
//	public Object[][] getData()
//	{
//		return new Object[][] {{"abcd@rty.com","Password@7890","ZARA COAT 3"},{"shetty@gmail.com","Iamking@000","ADIDAS ORIGINAL"}};
//	}
	
	// Method -2 - replace multi dimension array with  hashmap
//	HashMap<String,String> map = new HashMap<String,String>();
//	map.put("email", "abcd@rty.com");
//	map.put("password", "Password@7890");
//	map.put("productName", "ZARA COAT 3");
//	
//	HashMap<String,String> map1 = new HashMap<String,String>();
//	map1.put("email", "shetty@gmail.com");
//	map1.put("password", "Iamking@000");
//	map1.put("productName", "ADIDAS ORIGINAL");
	
}
