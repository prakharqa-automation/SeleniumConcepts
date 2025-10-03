package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DuplicateElement {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		
		br.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By forgotPwd = By.linkText("Forgotten Password1");
		By loginLink = By.linkText("Login");
		
		eu.doClick(forgotPwd);
		eu.doClick(loginLink);
		
		br.quitBrowser();
		
	}

}
