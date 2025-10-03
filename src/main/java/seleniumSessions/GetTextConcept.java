package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GetTextConcept {

	public static void main(String[] args) {
		
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		
		br.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By header = By.tagName("h2");
		By forgotLinkText = By.linkText("Forgotten Password");
		By registerAccountText = By.xpath("//div[@id='content']//div[@class='well']/p[contains(text(),'By creating')]");
		By emailId = By.id("input-email");
		
		System.out.println(eu.doGetText(header));
		System.out.println(eu.doGetText(forgotLinkText));
		System.out.println(eu.doGetText(registerAccountText));
		System.out.println("*******************");
		
		System.out.println(eu.doGetAttribute(forgotLinkText, "href"));
		System.out.println(eu.doGetAttribute(emailId, "placeholder"));
		
		eu.doSendKeys(emailId, "admin@gmail.com");
		System.out.println(eu.doGetAttribute(emailId, "value"));
		
		br.quitBrowser();
		
	}

}
