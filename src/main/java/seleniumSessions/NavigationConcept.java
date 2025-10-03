package seleniumSessions;

import org.openqa.selenium.WebDriver;

public class NavigationConcept {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		
		br.launchURL("https://www.google.com");
		System.out.println("Current title: "+br.getPageTitle());
		
		driver.navigate().to("https://www.amazon.ca");
		System.out.println("Title after navigation: "+br.getPageTitle());
		
		driver.navigate().back();
		System.out.println("Title after navigation backword: "+br.getPageTitle());
		
		driver.navigate().forward();
		System.out.println("Title after navigate forword: "+br.getPageTitle());
		
		driver.navigate().back();
		System.out.println("Title after navigation backword: "+br.getPageTitle());
		
		br.quitBrowser();
		
	}

}
