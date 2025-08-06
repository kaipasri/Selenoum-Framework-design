package rahulshettyacademy.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class StepDefinitionImple extends BaseTest {
	
	public LandingPage landingPage;
	public ProductCatalogue productcatalogue;
	ConfirmationPage confirmationPage;
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException
	{
		landingPage = launchApplication();
	}
	
	@Given ("^Logged in with username(.+)and password (.+)$")
	
	public void logged_in_username_and_password(String username,String password)
	{
		 productcatalogue=landingPage.loginApplication(username,password);
	}
	
	
	 @When("^I add product (.+) to Cart$")
	 public void i_add_product_to_cart(String productName)
	 {
		 List<WebElement> products = productcatalogue.getProductList();
		 productcatalogue.addProductToCart(productName);
	 }
	 
	 @When("^Checkout (.+) and submit the order$")
	 public void checkout_submit_order(String productName)
	 {
		 CartPage cartpage = productcatalogue.goToCartPage();
			
//			CartPage cartpage = new CartPage(driver);
			Boolean match =cartpage.verifyProductDisplay(productName);
			
			Assert.assertTrue(match);
			
			CheckoutPage checkOutPage =cartpage.goToCheckout();
			checkOutPage.selectCountry("India");
			 confirmationPage = checkOutPage.submitOrder();
	 }
	 
	 
	 @Then("{string} message is displayed on ConfirmationPage")
	 public void message_displayed_confirmationPage(String string)
	 {
			String confirmMessage = confirmationPage.getVerifyConfirmationMessage();
			Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
	 }

	 
}
