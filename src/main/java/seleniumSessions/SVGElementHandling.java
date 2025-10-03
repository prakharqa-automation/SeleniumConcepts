package seleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SVGElementHandling {

	public static void main(String[] args) throws InterruptedException {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		
//		br.launchURL("https://www.flipkart.com/");
//		By searchZIcon = By.xpath("(//*[local-name()='svg'])[1]");
//		eu.doClick(searchZIcon);
		
		br.launchURL("https://petdiseasealerts.org/forecast-map#/");
		Thread.sleep(7000);
		
		By frame = By.xpath("//iframe[contains(@id,'map-instance')]");
		driver.switchTo().frame(eu.getElement(frame));
		
		By stateNames = By.xpath("//*[local-name()='svg' and @id='map-svg']/*[name()='g' and @id='features']/*[name()='g' and @id='regions']//*[name()='path']");
		
		//another way:
		//By stateNames1 = By.xpath("//*[local-name()='svg' and @id='map-svg']//*[name()='path']");
		
		System.out.println("Size : "+eu.getElementsCount(stateNames));
		
		List<WebElement> ls = eu.getElements(stateNames);
		for(WebElement e: ls) {
			String stateName = e.getAttribute("name");
			System.out.println(stateName);
		}
		
		br.quitBrowser();
	}

}
