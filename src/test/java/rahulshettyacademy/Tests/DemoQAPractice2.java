package rahulshettyacademy.Tests;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DemoQAPractice2 {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demoqa.com/elements");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//span[text()='Buttons']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		WebElement doubleClickButton = driver.findElement(By.xpath("//button[@id='doubleClickBtn']"));
		Actions actions = new Actions(driver);
		actions.doubleClick(doubleClickButton).build().perform();
		
		String doubleClickText = driver.findElement(By.xpath("//p[@id='doubleClickMessage']")).getText();
		Assert.assertEquals(doubleClickText, "You have done a double click");
		
		System.out.println("double click performed");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,350)", "");
		
		WebElement rightClickButton = driver.findElement(By.xpath("//button[@id='rightClickBtn']"));
		actions.contextClick(rightClickButton).build().perform();
		
		String rightClickText = driver.findElement(By.xpath("//p[@id='rightClickMessage']")).getText();
		Assert.assertEquals(rightClickText, "You have done a right click");
		
		System.out.println("right click performed");
		
		WebElement click = driver.findElement(By.xpath("//button[text()='Click Me']"));
		actions.click(click).build().perform();
		
		String clickText = driver.findElement(By.xpath("//p[@id='dynamicClickMessage']")).getText();
		Assert.assertEquals(clickText, "You have done a dynamic click");
		
		System.out.println("click performed");
		
		//links
		
		driver.findElement(By.xpath("//span[text()='Links']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		WebElement Home = driver.findElement(By.xpath("//a[@id='simpleLink']"));
		actions.keyDown(Keys.CONTROL).moveToElement(Home).click().perform();
		
		
		
		
		
		
		

	}

}
