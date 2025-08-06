package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {
	
	WebDriver driver;
	
	@FindBy(xpath="//div[@class='cartSection']/h3")
	private List<WebElement> cartProducts;
	
	@FindBy(xpath="//button[contains(text(),'Checkout')]")
	WebElement checkOutEle;
	
	public CartPage(WebDriver driver)
	{
		super(driver);
		//initialization required
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	//WebElement userEmail1 = driver.findElement(By.xpath("//input[@id='userEmail']"));
	//Page Factory
	

	
	By productsBy = By.cssSelector(".mb-3");
	By addTocart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");
	
	public Boolean verifyProductDisplay(String productName)
	{
		Boolean match = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equals(productName));
		return match;
	}

	public CheckoutPage goToCheckout()
	{
		checkOutEle.click();
		return new CheckoutPage(driver);
	}
	

	

	
	
}
