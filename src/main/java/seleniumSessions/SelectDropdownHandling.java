package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdownHandling {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);

		br.launchURL("https://www.orangehrm.com/en/contact-sales");
		
		By country = By.xpath("//select[@name='Country']");
		By employee = By.id("Form_getForm_NoOfEmployees");
		
		//eu.doSelectByIndex(country, 5);
		eu.doSelectByVisibleText(country, "India");
		eu.doSelectByValue(employee, "51 - 200");
		
		//br.quitBrowser();

	}

}
