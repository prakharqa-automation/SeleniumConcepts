package seleniumSessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ImplicitlyWaitConcept {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		driver.manage().window().maximize();
		
		//implicit wait
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		br.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By email = By.id("input-email11");
		By inputPwd = By.id("input-password");
		By loginBtn = By.xpath("//input[@value='Login']");
		
		eu.doSendKeys(email, "test@gmail.com"); //10 seconds
		eu.doSendKeys(inputPwd, "test@123"); //10 seconds
		eu.doClick(loginBtn); //10 seconds
		
	}

}
