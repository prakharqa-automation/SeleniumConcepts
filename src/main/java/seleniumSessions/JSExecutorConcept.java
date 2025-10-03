package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class JSExecutorConcept {

	public static void main(String[] args) throws InterruptedException {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		driver.manage().window().maximize();
		//br.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		br.launchURL("https://classic.crmpro.com/index.html");
		
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		String title = js.executeScript("return document.title").toString();
//		System.out.println(title);
		
		JavaScriptUtil js = new JavaScriptUtil(driver);
		
		String title = js.getTitleByJS();
		System.out.println("title: "+title);
		
		String url = js.getURLByJS();
		System.out.println("url: "+url);
		
		js.generateJSAlert("Hello Testing");
		
		//to capture the text of entire page.
		System.out.println(js.getPageInnerText());
		Thread.sleep(2000);
		//js.scrollMiddleOfPage();
		
		By alertReminder = By.xpath("//h3[text()='Alerts & Reminders']");
		js.scrollIntoView(eu.getElement(alertReminder));
		
		js.drawBorder(eu.getElement(alertReminder));
		
		js.flash(eu.getElement(alertReminder));
		
		Thread.sleep(5000);
		br.quitBrowser();
	}

}
