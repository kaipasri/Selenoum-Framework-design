package rahulshettyacademy.Tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class StandAloneTestPractice {

	public static void main(String[] args) {
		
		String productNameoR = "ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/client");
		
		driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("abcd@rty.com");
		driver.findElement(By.xpath("//input[@id='userPassword']")).sendKeys("Password@7890");
		driver.findElement(By.xpath("//input[@type='submit' and @value='Login']")).click();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		List<WebElement> products =driver.findElements(By.xpath("//div[@class='card-body']/h5/b"));
		
		for(int i=0 ; i<products.size();i++)
		{
			String productName = products.get(i).getText();
			System.out.println("The product name is "+productName);
			if(productName.equals(productNameoR))
			{
				driver.findElement(By.xpath("//b[contains(text(),'ZARA COAT 3')]/ancestor::div[@class='card-body']/button[2]")).click();
			}
			
			
		}
		System.out.println("The product has been added to cart");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
		
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		System.out.println("the item is visible in the cart");
		
		List<WebElement> cartProducts = driver.findElements(By.xpath("//div[@class='cartSection']/h3"));
		
		Boolean match = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equals(productNameoR));
		
		Assert.assertTrue(match);
		

		
		driver.findElement(By.xpath("//button[contains(text(),'Checkout')]")).click();
		

		
		driver.findElement(By.xpath("//div[@class='actions']/a")).click();
		
		String confirmedMessage = driver.findElement(By.xpath("//h1[@class='hero-primary']")).getText();
		
		System.out.println(confirmedMessage);
		System.out.println("///////");
		
		Assert.assertEquals(confirmedMessage, "THANKYOU FOR THE ORDER.");
		
		driver.close();

	}

}
