package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcept {
	
	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//find a webelement + perform an action
		
		// 1st way:
//		driver.findElement(By.id("input-email")).sendKeys("admin@mail.com");
//		driver.findElement(By.id("input-password")).sendKeys("admin");
		
		//2nd way:
//		WebElement emailId =  driver.findElement(By.id("input-email"));
//		WebElement password = driver.findElement(By.id("input-password"));
//		
//		emailId.sendKeys("admin@mail.com");
//		password.sendKeys("admin");
		
		//3. By locator: Object Repo
		//collection of all the web element.
		
//		By emailId =  By.id("input-email");
//		By password =  By.id("input-password");
//		
//		WebElement email = driver.findElement(emailId);
//		WebElement userPassword = driver.findElement(password);
//		
//		
//		email.sendKeys("admin@mail.com");
//		userPassword.sendKeys("admin");
		
		//4. By Locator + Generic Function
		
//		By emailId =  By.id("input-email");
//		By password =  By.id("input-password");
//		
//		getElement(emailId).sendKeys("admin@mail.com");
//		getElement(password).sendKeys("admin");
		
		//5. By Locator + Generic Function for Web element and sendkeys
//		By emailId =  By.id("input-email");
//		By password =  By.id("input-password");
//		
//		doSendKeys(emailId, "admin@gmail.com");
//		doSendKeys(password, "admin");
		
		//6. By Locator + Generic Function for Web element and sendkeys in some 
		//   util class
		By emailId =  By.id("input-email");
		By password =  By.id("input-password");
		
		ElementUtil eleUtil = new ElementUtil(driver);
		eleUtil.doSendKeys(emailId, "admin@mail.com");
		eleUtil.doSendKeys(password, "admin");
		
	}
	

}
