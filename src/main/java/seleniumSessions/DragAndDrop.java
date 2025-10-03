package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		driver.manage().window().maximize();
		br.launchURL("https://jqueryui.com/droppable/");

		By frame1 = By.xpath("//iframe[@class='demo-frame']");
		By source = By.xpath("//div[@id='draggable']");
		By target = By.xpath("//div[@id='droppable']");

		driver.switchTo().frame(eu.getElement(frame1));

		Actions act = new Actions(driver);
//		act
//			.clickAndHold(eu.getElement(source))
//				.moveToElement(eu.getElement(target)).release().perform();
//		
		//another way:
		act.dragAndDrop(eu.getElement(source), eu.getElement(target)).perform();
		
	}

}
