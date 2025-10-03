package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SelectDropDownAllOptions {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);

		br.launchURL("https://www.orangehrm.com/en/contact-sales");
		
		//By options = By.xpath("//select[@name='Country']/option");
		By country = By.xpath("//select[@name='Country']");
		//By employee = By.id("Form_getForm_NoOfEmployees");
		
		eu.getDropDownOptionsTextList(country);
		System.out.println("Size: "+eu.getDropDownOptionsSize(country));
		
		br.quitBrowser();
	}

}
