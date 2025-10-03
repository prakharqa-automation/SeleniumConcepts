package seleniumSessions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class PsuedoElement {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		driver.manage().window().maximize();
		br.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		String firstNameJS = "return window.getComputedStyle(document.querySelector(\"label[for='input-firstname']\"),'::before').getPropertyValue('content');";
		JavascriptExecutor js = ((JavascriptExecutor) driver);
		String mandField =  js.executeScript(firstNameJS).toString();
		System.out.println(mandField);
		if(mandField.contains("*")) {
			System.out.println("first name is mandatory field");
		}else {
			System.out.println("first name is not mandatory field");
		}
	}

}
