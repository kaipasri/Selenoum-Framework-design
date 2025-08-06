package rahulshettyacademy.Tests;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LinksInNewTab {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demoqa.com/elements");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,350)", "");
		
		driver.findElement(By.xpath("//span[text()='Links']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
//		Actions actions = new Actions(driver);
//		WebElement Home = driver.findElement(By.xpath("//a[@id='simpleLink']"));
//		actions.keyDown(Keys.CONTROL).moveToElement(Home).click().perform();
		
		driver.findElement(By.xpath("//a[@id='simpleLink']")).sendKeys(Keys.CONTROL,Keys.ENTER);
//		driver.findElement(By.xpath("//a[@id='simpleLink']")).sendKeys(Keys.CONTROL,Keys.ENTER);
		System.out.println("opened in new tab");
		
		List<WebElement> links = driver.findElements(By.xpath("//p/a"));
		System.out.println(links.size());
		for(int i=0;i<links.size();i++)
		{
			String keyboard = Keys.chord(Keys.CONTROL,Keys.ENTER);
			System.out.println(links.get(i).getText());
			
			links.get(i).sendKeys(keyboard);
			System.out.println();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			
		}
		
//		Set<String> countTabs=driver.getWindowHandles();
//		
//		Iterator<String> itr = countTabs.iterator();
//		
//		while(itr.hasNext())
//		{
//			driver.switchTo().window(itr.next());
//		}
//		System.out.println(countTabs.size());
		
//		String keyboard = Keys.chord(Keys.CONTROL,Keys.ENTER);
//		links.get(i).sendKeys(keyboard):
		
//		
	
		
		
		

	}

}
