package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class IFrameComplexScenario {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		br.launchURL("https://selectorshub.com/iframe-scenario/");
		
		By frameId1 = By.id("pact1");
		By firstElement = By.id("inp_val");
		By firstElementBtn = By.id("lost");
		
		By frameId2 = By.id("pact2");
		By secondElement = By.id("jex");
		By secondElementBtn = By.id("connect");
		
		By frameId3 = By.id("pact3");
		By thirdElement = By.id("glaf");
		By thirdElementBtn = By.id("close");
		
		
		driver.switchTo().frame(eu.getElement(frameId1));
		eu.doSendKeys(firstElement, "QA");
		eu.doClick(firstElementBtn);
		
		driver.switchTo().frame(eu.getElement(frameId2));
		eu.doSendKeys(secondElement, "Selenium");
		eu.doClick(secondElementBtn);
		
		driver.switchTo().frame(eu.getElement(frameId3));
		eu.doSendKeys(thirdElement, " Automation");
		eu.doClick(thirdElementBtn);
		
		driver.switchTo().parentFrame();
		eu.doSendKeys(secondElement, " Testing");
		
		driver.switchTo().parentFrame();
		eu.doSendKeys(firstElement, " JAVA");
		
		driver.switchTo().parentFrame();//it could be frame(if any more frame) or page
		
		By header = By.tagName("h3");
		System.out.println(eu.doGetText(header));
		
		
		
		
		//br.quitBrowser();
	}

}
