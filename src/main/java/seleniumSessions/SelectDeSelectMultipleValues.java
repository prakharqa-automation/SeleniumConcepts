package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDeSelectMultipleValues {

	public static void main(String[] args) throws InterruptedException {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);

		br.launchURL("https://demo.mobiscroll.com/select/multiple-select");
		By clickDropDown = By.xpath("//select[@id='multiple-select-select']/preceding-sibling::label");
		By multiOption = By.xpath("//select[@multiple]");
		//Select select = new Select(eu.getElement(multiOption));
		
		eu.doClick(clickDropDown);
		Thread.sleep(5000);
		eu.doSelectByValue(multiOption, "2");
		eu.doSelectByVisibleText(multiOption, "Home, Garden & Tools");
		eu.doSelectByIndex(multiOption, 8);
		
	}

}
