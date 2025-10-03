package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WaitForTitleAndURL {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		driver.manage().window().maximize();

		br.launchURL("https://classic.crmpro.com/");
		By pricingLink = By.linkText("Pricing");
		
		eu.clickWhenReady(pricingLink, 10);
		eu.waitForTitleContains(10, "PRICING11");
	}

}
