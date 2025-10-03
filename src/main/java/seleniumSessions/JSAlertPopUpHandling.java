package seleniumSessions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JSAlertPopUpHandling {

	public static void main(String[] args) throws InterruptedException {
		//js alerts
		//1. alert()
		//2. 
		//3.
		
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		br.launchURL("https://the-internet.herokuapp.com/javascript_alerts");
		
		By clickJSAlert = By.xpath("//button[text()='Click for JS Alert']");
		By jsConfirm = By.xpath("//button[text()='Click for JS Confirm']");
		By jsPrompt = By.xpath("//button[text()='Click for JS Prompt']");
		
		eu.doClick(clickJSAlert);
		Thread.sleep(4000);
		Alert alert = driver.switchTo().alert();
		
		System.out.println(alert.getText());
		alert.accept();
		
		System.out.println("*******************************");
		
		eu.doClick(jsConfirm);
		Thread.sleep(4000);
		System.out.println(alert.getText());
		alert.dismiss();
		
		System.out.println("*******************************");
		eu.doClick(jsPrompt);
		Thread.sleep(4000);
		System.out.println(alert.getText());
		alert.sendKeys("automation");
		alert.accept();
		
		Thread.sleep(4000);
		
		br.quitBrowser();
	}

}
