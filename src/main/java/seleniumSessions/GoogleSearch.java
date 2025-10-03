package seleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class GoogleSearch {

	public static void main(String[] args) throws InterruptedException {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);

		br.launchURL("https://www.google.com");
		
		By searchField = By.xpath("//textarea[@title='Search']");
		eu.doSendKeys(searchField, "Cypress Testing");
		
		Thread.sleep(5000);
		
		By suggestions = By.xpath("//ul[@class='G43f7e']//div[@class='wM6W7d']/span");
		
		List<WebElement> suggestionList = eu.getElements(suggestions);
		System.out.println("Total Suggestions: "+eu.getElementsCount(suggestions));
		for(WebElement e: suggestionList) {
			String text = e.getText();
			System.out.println(text);
			if(text.contains("jobs")) {
				e.click();
				break;
			}
		}
		
//		Thread.sleep(9000);
//		br.quitBrowser();

	}

}
