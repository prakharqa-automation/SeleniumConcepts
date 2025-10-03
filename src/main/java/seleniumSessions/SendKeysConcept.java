package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SendKeysConcept {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		
		br.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		String name = "Roy";
		String desg = "SDET";
		
		//eu.doSendKeys(By.id("input-email"), "null");
		
		driver.findElement(By.id("input-email")).sendKeys(name," ",desg," ","Prom");
		
		br.quitBrowser();
	}

}
