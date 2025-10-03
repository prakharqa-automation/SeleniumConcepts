package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ElementClickWithWait {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		driver.manage().window().maximize();

		br.launchURL("https://classic.crmpro.com/");
		
		By signupLink = By.linkText("Sign Up");
		eu.clickWhenReady(signupLink, 10);
		

	}

}
