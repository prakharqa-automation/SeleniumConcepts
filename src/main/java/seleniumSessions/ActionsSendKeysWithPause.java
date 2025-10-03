package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsSendKeysWithPause {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		driver.manage().window().maximize();
		br.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By SearchField = By.name("search");
		String searchKey = "macbook";
		Actions act = new Actions(driver);
		char ch[] = searchKey.toCharArray();
		
		for(char c:ch) {
			act.sendKeys(eu.getElement(SearchField), String.valueOf(c)).pause(500).perform();
		}
		
		
		
		
		
	}

}
