package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FrameHandling {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		br.launchURL("https://www.londonfreelance.org/courses/frames/index.html");
		
		//driver.switchTo().frame(2);
		driver.switchTo().frame("main");
		By header = By.tagName("h2");
		System.out.println(eu.doGetText(header));
		
		br.quitBrowser();
	}

}
