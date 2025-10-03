package seleniumSessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitlyWaitConcept {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		driver.manage().window().maximize();

		br.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		
		
		By email = By.id("input-email1");
		By inputPwd = By.id("input-password");
		By loginBtn = By.xpath("//input[@value='Login1']");
		
		
		eu.waitForElementVisible(email, 10).sendKeys("test@gmail.com");
		eu.doSendKeys(inputPwd, "test@123");
		eu.waitForElementPresence(loginBtn, 5).click();

	}
	
	

}
