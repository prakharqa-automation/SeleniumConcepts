package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MoveToElementConcept {

	public static void main(String[] args) throws InterruptedException {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		driver.manage().window().maximize();
		
//		br.launchURL("http://mrbool.com/search/?txtsearch=how-to-create-menu-with-submenu-using-css-html");
//		By contentMenu = By.xpath("//a[contains(text(),'Content ')]");
//		By coursesLink = By.linkText("COURSES");
//		eu.handleParentSubMenu(contentMenu, coursesLink);
		
		br.launchURL("https://www.spicejet.com/");
		Thread.sleep(3000);
		By parentMenu = By.xpath("//div[text()='Add-ons']");
		By childLink = By.xpath("//a[@data-testid='test-id-SpiceCafé']//div[text()='SpiceCafé']");
		eu.handleParentSubMenu(parentMenu, childLink);
		
		System.out.println(br.getPageTitle());
		
		br.quitBrowser();
	}

}
