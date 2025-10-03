package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginTest {

	public static void main(String[] args) {
		BrowserUtil brUtil = new BrowserUtil();
		WebDriver driver =  brUtil.launchBrowser("chrome");
		
		brUtil.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		System.out.println("Page Title: "+ brUtil.getPageTitle());
		System.out.println("Current URL: "+ brUtil.getPageCurrentURL());
		
		By emailId =  By.id("input-email");
		By password =  By.id("input-password");
		
		ElementUtil eleUtil = new ElementUtil(driver);
		
		eleUtil.doSendKeys(emailId, "admin@mail.com");
		eleUtil.doSendKeys(password, "admin");
		
		brUtil.quitBrowser();
		
	}

}
