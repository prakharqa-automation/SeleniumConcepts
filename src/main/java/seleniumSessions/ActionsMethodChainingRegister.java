package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMethodChainingRegister {

	public static void main(String[] args) throws InterruptedException {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		driver.manage().window().maximize();
		
		br.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		Actions act = new Actions(driver);
		By firstName = By.id("input-firstname");
		
		act.sendKeys(eu.getElement(firstName), "Peter")
			.sendKeys(Keys.TAB)
			.pause(1000)
			.sendKeys("Katyal")
			.sendKeys(Keys.TAB)
			.pause(1000)
			.sendKeys("Katyal@peternavaro1.com")
			.sendKeys(Keys.TAB)
			.pause(1000)
			.sendKeys("9861235611")
			.sendKeys(Keys.TAB)
			.pause(1000)
			.sendKeys("selenium")
			.sendKeys(Keys.TAB)
			.pause(1000)
			.sendKeys("selenium")
			.sendKeys(Keys.TAB)
			.pause(1000)
			.sendKeys(Keys.TAB)
			.sendKeys(Keys.TAB)
			.pause(1000)
			.sendKeys(Keys.SPACE)
			.pause(1000)
			.sendKeys(Keys.TAB)
			.pause(1000)
			.sendKeys(Keys.ENTER)
			.build().perform();
		
		Thread.sleep(10000);
		br.quitBrowser();
			
	}

}
