package seleniumSessions;

import java.util.Properties;

//import org.openqa.selenium.WebDriver;

public class OpenCartTest {

	public static void main(String[] args) {
		//String browser = "chrome";
		ReadProperty propReader = new ReadProperty();
		Properties prop = propReader.initProp();
		
		BrowserUtil brUtil = new BrowserUtil();
		brUtil.launchBrowser(prop.getProperty("browser"));
		
		brUtil.launchURL(prop.getProperty("url"));
		
		String actTitle =  brUtil.getPageTitle();
		System.out.println("Page title: "+actTitle);
		
		if(actTitle.equals("Your Store")) {
			System.out.println("title is correct");
		}else {
			System.out.println("title is not correct");
		}
		
		String currUrl = brUtil.getPageCurrentURL();
		System.out.println(currUrl);
		
		if(currUrl.contains("opencart")) {
			System.out.println("Current url is correct");
		}else {
			System.out.println("Current url is not correct");
		}
		
		brUtil.quitBrowser();
	}

}
