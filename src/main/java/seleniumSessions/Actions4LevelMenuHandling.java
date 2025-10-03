package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class Actions4LevelMenuHandling {

	public static void main(String[] args) throws InterruptedException {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		driver.manage().window().maximize();
		br.launchURL("https://www.bigbasket.com/");
		
		By shopeByCat = By.xpath("//header//div[contains(@class,'Header___StyledCategoryMenu2')]//button");
		//By beverages = By.xpath("//header//div[contains(@class,'Header___StyledCategoryMenu2')]/div[contains(@class,'Backdrop')]//nav//a[text()='Beverages']");
		By beverages = By.linkText("Beverages");
		//By tea = By.xpath("((//div[contains(@id,'headlessui-menu-items')])[1]/nav/ul)[2]/li/a[text()='Tea']");
		By tea = By.linkText("Tea");
		//By teaBags = By.xpath("((//div[contains(@id,'headlessui-menu-items')])[1]/nav/ul)[3]/li/a[text()='Tea Bags']");
		By teaBags = By.linkText("Green Tea");
		System.out.println("Title: "+br.getPageTitle());
		
		eu.doClick(shopeByCat);
		Thread.sleep(3000);
		
		Actions act = new Actions(driver);
		
		act.moveToElement(eu.getElement(beverages)).perform();
		Thread.sleep(3000);
		
		act.moveToElement(eu.getElement(tea)).perform();
		Thread.sleep(3000);
		
		eu.doClick(teaBags);
		Thread.sleep(3000);
		
		System.out.println("Title: "+br.getPageTitle());
		
		
	}

}
