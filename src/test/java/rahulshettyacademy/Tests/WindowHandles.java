package rahulshettyacademy.Tests;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowHandles {

	public static void main(String[] args) {
WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,350)", "");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.xpath("//div/h5[text()='Alerts, Frame & Windows']")).click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		

		
//		driver.findElement(By.xpath("//div[text()='Elements']")).click();
		
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		
		
//		WebElement element = driver.findElement(By.xpath("//div[text()='Alerts, Frame & Windows']"));
		
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		js.executeScript("window.scrollBy(0,350)", "");
//		js.executeScript("arguments[0],click();", element);
//		Actions actions = new Actions(driver);
//		actions.doubleClick(driver.findElement(By.xpath("//div[text()='Alerts, Frame & Windows']"))).perform();
//		actions.moveToElement(element).click().perform();
//		driver.findElement(By.xpath("//div[text()='Alerts, Frame & Windows']")).click();
		
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//span[text()='Browser Windows']")).click();
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.findElement(By.xpath("//div[@id='windowButtonWrapper']/button[@id='windowButton' and text()='New Window']")).click();
		driver.findElement(By.xpath("//div[@id='windowButtonWrapper']/button[@id='windowButton' and text()='New Window']")).click();
		Set<String> handles = driver.getWindowHandles();
		Iterator<String> iteraror = handles.iterator();
		String parentWindow = driver.getWindowHandle();
		
		while(iteraror.hasNext())
		{
			String childWindow = iteraror.next();
			
			if(!parentWindow.equals(childWindow))
			{
				driver.switchTo().window(childWindow);
				
				String s =driver.switchTo().window(childWindow).getTitle();
				String str =driver.findElement(By.xpath("//h1[@id='sampleHeading']")).getText();
				System.out.println("============"+s+"=============");
				System.out.println("============"+str+"=============");
				driver.close();
			}
			
			
			
		}
		
		driver.switchTo().window(parentWindow);
		System.out.println("switched to parent window");
		
		
		

	}

}
