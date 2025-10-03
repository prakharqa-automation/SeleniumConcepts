package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ElementIsDisplayed {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);

		br.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		By emailId = By.id("input-email");
		By forgotPwd = By.linkText("Forgotten Password");
		//By logo = By.className("img-responsive");
		
		System.out.println(eu.doIsDisplayed(emailId));
		
		System.out.println(eu.isElementDisplayedCount(emailId));
		
		System.out.println(eu.isElementDisplayedCount(forgotPwd, 3));
		
		br.quitBrowser();

	}

}
