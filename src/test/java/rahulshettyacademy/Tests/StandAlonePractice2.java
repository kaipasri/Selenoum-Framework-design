package rahulshettyacademy.Tests;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class StandAlonePractice2 {

	public static void main(String[] args) {
		String product = "ADIDAS ORIGINAL";
		WebDriver driver = new ChromeDriver();
		
		
		driver.get("https://rahulshettyacademy.com/client");
		
		
		driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("abcd@rty.com");
		driver.findElement(By.xpath("//input[@id='userPassword']")).sendKeys("Password@7890");
		driver.findElement(By.xpath("//input[@id='login']")).click();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//		driver.findElement(By.xpath("//h6[contains(text(),'Categories')]/parent::div//div/label[contains(text(),'fashion')]//preceding-sibling::input[@type='checkbox'][1]")).click();
		
		driver.findElement(By.xpath("//b[contains(text(),'ADIDAS ORIGINAL')]/ancestor::div[@class='card-body']/button/i[@class='fa fa-shopping-cart']")).click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
		
		Actions actions = new Actions(driver);
		WebElement ele = driver.findElement(By.cssSelector("[routerlink*='cart']"));
		actions.doubleClick(ele).perform();
		
//		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		driver.navigate().back();
		
		driver.findElement(By.xpath("//b[contains(text(),'IPHONE 13 PRO')]/ancestor::div[@class='card-body']/button/i[@class='fa fa-shopping-cart']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='toast-container']")));
		
//		driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
		
		actions.doubleClick(ele).perform();
		
		List<WebElement> products =driver.findElements(By.xpath("//div[@class='cartSection']/h3"));
		for (int i=0;i<products.size();i++)
		{
			String productName = products.get(i).getText();
			
			Assert.assertEquals(productName, "IPHONE 13 PRO");
		}
		
		
		
		
		

	}

}
