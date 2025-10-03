package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class IFrameHandling {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		br.launchURL("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
		
		By imgClick = By.xpath("//div[@id='imageTemplateContainer']/img");
		eu.doClick(imgClick);
		
		By frame1 = By.xpath("//iframe[contains(@id,'frame-one')]");
		By proposal_name = By.xpath("//input[@id='RESULT_TextField-1']");
		
		driver.switchTo().frame(driver.findElement(frame1));
		
		eu.doSendKeys(proposal_name, "Berry Crowman");
		
		driver.switchTo().defaultContent();//back to main page
		
		
		//br.quitBrowser();
	}

}
