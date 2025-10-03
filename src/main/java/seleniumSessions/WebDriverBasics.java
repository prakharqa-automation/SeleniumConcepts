package seleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverBasics {

	public static void main(String[] args) {
		
		//open the browser:
		WebDriver driver = new ChromeDriver();
		//WebDriver driver = new FirefoxDriver();
		
		//enter url:
		driver.get("https://www.google.com");
		
		//capture title
		String title = driver.getTitle();
		System.out.println("Page Title: "+title);
		
		//get the url:
		System.out.println("Current Url: "+driver.getCurrentUrl());
		
		//closing the browser:
		driver.close();
		
	}

}
