package seleniumSessions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickAction {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		driver.manage().window().maximize();
		br.launchURL("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		
		By rightClickButton = By.xpath("//span[text()='right click me']");
		By cutClickButton = By.xpath("//span[text()='Cut']");
		
		Actions act = new Actions(driver);
		act.contextClick(eu.getElement(rightClickButton)).perform();
		eu.doClick(cutClickButton);
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		
		//br.quitBrowser();

	}

}
