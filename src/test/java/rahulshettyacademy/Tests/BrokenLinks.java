package rahulshettyacademy.Tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;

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

public class BrokenLinks {

	public static void main(String[] args) throws IOException {
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/elements");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,350)", "");
		
		driver.findElement(By.xpath("//span[text()='Broken Links - Images']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		List<WebElement> links = driver.findElements(By.xpath("//div/p/following-sibling::a"));
		
		for(int i=0;i<links.size();i++)
		{
			String linkURL =links.get(i).getAttribute("href");
//			System.out.println(linkURL);
			URL url = new URL(linkURL);
			URLConnection urlConnection =url.openConnection();
			HttpURLConnection httpURLconnection = (HttpURLConnection) urlConnection;
			httpURLconnection.setConnectTimeout(5000);
			httpURLconnection.connect();
			if(httpURLconnection.getResponseCode()==200)
				System.out.println(linkURL+" "+httpURLconnection.getResponseMessage());
			else
				System.err.println(linkURL+"-"+httpURLconnection.getResponseCode());
			
			httpURLconnection.disconnect();
			
			String linkUrl = links.get(i).getAttribute("href")l
					
			URL url = new URL(linkUrl);
			URLConnection urlConnection=			url.openConnection();
			HttpURLConnection httpURLConnection = (httpURLConnection) urlConnection;
			httpURLConnection.connect();
		}
		

	}

}
