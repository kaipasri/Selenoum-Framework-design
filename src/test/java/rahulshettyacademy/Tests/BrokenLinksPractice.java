package rahulshettyacademy.Tests;

import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BrokenLinksPractice {

	public static void main(String[] args) throws IOException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver() ;
		
		driver.get("https://demoqa.com/elements");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,350)", "");
		
		driver.findElement(By.xpath("//span[text()='Broken Links - Images']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		List<WebElement> links = driver.findElements(By.xpath("//p/following-sibling::a"));
		for(int i=0;i<links.size();i++)
		{
			String linkUrl = links.get(i).getAttribute("href");
			URL url = new URL(linkUrl);
			URLConnection urlconnection =url.openConnection();
			HttpURLConnection httpurlconnection = (HttpURLConnection)urlconnection;
			if(httpurlconnection.getResponseCode()==200)
			{
				System.out.println(httpurlconnection.getResponseMessage());
			}
			else
			{
				System.out.println(httpurlconnection.getResponseCode());
			}
			httpurlconnection.disconnect();
		}
		
		WebElement image1 = driver.findElement(By.xpath("//p[contains(text(),'Valid')]/following-sibling::img[1]"));
		
		if(image1.getAttribute("natutalWidth").equals("0"))
		{
			System.out.println("imgage1 is broken");
		}
		
		WebElement image2= driver.findElement(By.xpath("//p[contains(text(),'Valid')]/following-sibling::img[2]"));
		if(image2.getAttribute("naturalWidth").equals("0"))
		{
			System.out.println("images broken");
		}
			else
			{
				System.out.println("its not");
			}
		}
		
		

	}


