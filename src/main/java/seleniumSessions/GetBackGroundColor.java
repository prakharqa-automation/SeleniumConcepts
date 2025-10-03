package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GetBackGroundColor {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		driver.manage().window().maximize();
		br.launchURL("https://classic.crmpro.com/index.html");
		
		By loginbtn = By.xpath("//input[@value='Login']");
		
		String color = eu.getElement(loginbtn).getCssValue("backgroundColor");
		
		System.out.println(color);
	}

}
