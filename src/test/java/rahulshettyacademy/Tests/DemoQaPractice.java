package rahulshettyacademy.Tests;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.awt.Window;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class DemoQaPractice {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demoqa.com/elements");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//span[text()='Text Box']")).click();
		
		driver.findElement(By.xpath("//input[@id='userName']")).sendKeys("sai");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("abc@xyz.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.findElement(By.xpath("//textarea[@id='currentAddress']")).sendKeys("Flat 402");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.findElement(By.xpath("//textarea[@id='permanentAddress']")).sendKeys("kadugodi");
		
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		js.executeScript("window.scr")
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		WebElement ele =driver.findElement(By.xpath("//button[@id='submit']"));
//		Point point = ele.getLocation();
		
//		System.out.println(point.getX());
//		System.out.println(point.getY());
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,350)", "");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		driver.manage().window().setPosition(point);
		ele.click();
		
		//checkbox
		driver.findElement(By.xpath("//span[text()='Check Box']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.findElement(By.xpath("//button[@title='Expand all']")).click();
		driver.findElement(By.xpath("//input[@id='tree-node-home']/parent::label/span[@class='rct-node-icon']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//span[text()='Public']/parent::label/span[@class='rct-checkbox']")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//span[text()='Downloads']/parent::label/span[@class='rct-checkbox']")).isEnabled());
		
		//radio button
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.xpath("//span[text()='Radio Button']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		
		js.executeScript("window.scrollBy(0,350)", "");
		
		driver.findElement(By.xpath("//label[@for='impressiveRadio']")).click();
		
		String radioText =driver.findElement(By.xpath("//span[@class='text-success']")).getText();
		Assert.assertEquals(radioText, "Impressive");
		System.out.println("radio button clicked");
		
		//webTables
		driver.findElement(By.xpath("//span[text()='Web Tables']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		List<WebElement> rows = driver.findElements(By.xpath("//div[@role='row']"));
		List<WebElement> columns = driver.findElements(By.xpath("//div[@class='rt-td']"));
		int noOfRows = 3;
		int noOfColumns = 7;
		js.executeScript("window.scrollBy(0,350)", "");
		for(int i=1;i<=noOfRows;i++)
		{
			for(int j=1;j<=noOfColumns;j++)
			{
				String cellValue =driver.findElement(By.xpath("(//div[@class='rt-tbody']/div[@class='rt-tr-group']/div[@role='row'])["+i+"]/div[@class='rt-td']["+j+"]")).getText();
				System.out.println(cellValue);
				if(cellValue.equalsIgnoreCase("Cierra"))
				{
					if(cellValue.equalsIgnoreCase("Cierra"))
					{
						driver.findElement(By.xpath("(//div[@class='rt-tbody']/div[@class='rt-tr-group']/div[@role='row'])["+i+"]/div[@class='rt-td']["+noOfColumns+"]/div/span[@title='Edit']")).click();
					}
					
					driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("Cierra1");
					driver.findElement(By.xpath("//button[@id='submit']")).click();
				}
			}
		}
		
		driver.findElement(By.xpath("//button[@id='addNewRecordButton']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("l1");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("l2");
		driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("abc@xyz.com");
		driver.findElement(By.xpath("//input[@id='age']")).sendKeys("40");
		driver.findElement(By.xpath("//input[@id='salary']")).sendKeys("10000");
		driver.findElement(By.xpath("//input[@id='department']")).sendKeys("QA");
		driver.findElement(By.xpath("//button[@id='submit']")).click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		List<WebElement> edits = driver.findElements(By.xpath("//span[@title='Edit']"));
		
		Assert.assertEquals(edits.size(), 4);
		
		

	}

}
