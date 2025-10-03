package seleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TotalLinks {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		
		br.launchURL("https://www.amazon.ca/");
		
		List<WebElement> linksList =  driver.findElements(By.tagName("a"));
		
		//1. total links
		// System.out.println("Total Number of links: "+linksList.size());
		int linksWithText = 0;
		int linksWithoutText = 0;
		
		//2. Get text for all the links
//		for(WebElement e:linksList) {
//			if(e.getText().length() != 0) {
//				System.out.println(e.getText());
//				linksWithText ++;
//			}else {
//				linksWithoutText++;
//			}
//		}
		
		By links = By.tagName("a");
		By images = By.tagName("img");
		
		System.out.println("Total Links: "+eu.getElementsCount(links));
		System.out.println("Total Images: "+eu.getElementsCount(images));
		
		System.out.println("*****************");
		
		List<String> linksText = eu.getElementsTextList(links);
		System.out.println(linksText);
		
//		System.out.println("Links With Text: "+linksWithText);
//		
//		System.out.println("Links Without Text: "+linksWithoutText);
		
		//3. Check links is valid or not
		
		
		br.quitBrowser();
	}

}
