package rahulshettyacademy.Tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class ErrorValidationsTest extends BaseTest {

	@Test(groups= {"Errorhandling"})
	public void LoginErrorValidations() throws IOException , InterruptedException
	{
		String productName = "ZARA COAT 3";
		ProductCatalogue productcatalogue=landingPage.loginApplication("ad@rty.com", "Passrd@7890");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());	
	}
	
	@Test
	public void ProductErrorValidations() throws IOException , InterruptedException
	{
		String productName = "ZARA COAT 3";

		ProductCatalogue productcatalogue=landingPage.loginApplication("abcd@rty.com", "Password@7890");

		List<WebElement> products = productcatalogue.getProductList();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		productcatalogue.addProductToCart(productName);
		
		System.out.println("the produt has been added");
		
		CartPage cartpage = productcatalogue.goToCartPage();
		

		Boolean match =cartpage.verifyProductDisplay("ZARA COAT 33");
		
		Assert.assertFalse(match);
		
		
	
		
	}

}
