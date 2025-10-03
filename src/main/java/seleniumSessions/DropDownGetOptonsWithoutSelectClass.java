package seleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropDownGetOptonsWithoutSelectClass {

	public static void main(String[] args) {
		//1. select a value from drop down without using select class method
		//2. select a value from dropdown without using the select class
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);

		br.launchURL("https://www.orangehrm.com/en/contact-sales");
		
		By listCountry = By.xpath("//select[@name='Country']/option");
		eu.selectValueFromDropDownWithoutSelect(listCountry, "Canada");
		
		//br.quitBrowser();
	}

}
