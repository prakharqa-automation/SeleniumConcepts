package seleniumSessions;

import org.openqa.selenium.WebDriver;

public class AuthPopUpHandle {

	public static void main(String[] args) throws InterruptedException {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		br.launchURL("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		
		Thread.sleep(5000);
		
		br.quitBrowser();
	}

}
