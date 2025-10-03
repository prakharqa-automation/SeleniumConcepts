package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ElementIsDisabled {

	public static void main(String[] args) throws InterruptedException {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		br.launchURL("https://classic.freecrm.com/register/");
		
		By submitBtn = By.xpath("//button[@type='submit']");
		By checkBox = By.name("agreeTerms");
		
		System.out.println("Is Displayed : "+driver.findElement(submitBtn).isDisplayed());
		System.out.println("Is Enabled : "+driver.findElement(submitBtn).isEnabled());
		System.out.println("Checkbox Selected : "+driver.findElement(submitBtn).isSelected());
		
		System.out.println("********After clicking checkbox**********");
		
		eu.doClick(checkBox);
		System.out.println("Is Displayed : "+driver.findElement(submitBtn).isDisplayed());
		System.out.println("Checkbox Selected: "+driver.findElement(checkBox).isSelected());
		System.out.println("Is Enabled : "+driver.findElement(submitBtn).isEnabled());
		
		br.quitBrowser();
	}

}
