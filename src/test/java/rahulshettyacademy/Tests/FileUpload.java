package rahulshettyacademy.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FileUpload {

	public static void main(String[] args) throws AWTException, InterruptedException {
WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/elements");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,350)", "");
		
		driver.findElement(By.xpath("//span[text()='Upload and Download']")).click();
		
		// method 1 - directly using send keys method
//		driver.findElement(By.xpath("//input[@id='uploadFile']")).sendKeys("C:\\FileUpload\\sampleFile.jpeg");
		
		// Using Robot class
//		driver.findElement(By.xpath("//input[@id='uploadFile']")).click();
		
		JavascriptExecutor js1 = (JavascriptExecutor)driver;
		js1.executeScript("arguments[0].click();", driver.findElement(By.xpath("//input[@id='uploadFile']")));
		
		//1) copy file path into clipboard CCtrl+c
		
		//2 Ctrl+v
		
		//3) click on return/enter key
		
		StringSelection filePathSelection = new StringSelection("C:\\FileUpload\\sampleFile.jpeg");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePathSelection, null);
		
		StringSelection filepathselection = new StringSelection ();
		Toolkit.getDefaultToolkit().getSystemClipboard().set
		
		
		Thread.sleep(3000);
		Robot rb = new Robot();
		
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_CONTROL);
		
		Thread.sleep(3000);
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		

	}

}
