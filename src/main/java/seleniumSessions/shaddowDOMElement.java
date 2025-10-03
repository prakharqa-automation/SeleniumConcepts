package seleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class shaddowDOMElement {

	public static void main(String[] args) throws InterruptedException {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);
		driver.manage().window().maximize();
		br.launchURL("https://selectorshub.com/iframe-in-shadow-dom/");
		Thread.sleep(15000);
//		By pizzaInput = By.id("pizza");
//		eu.doSendKeys(pizzaInput, "veg pizza");
		
		JavascriptExecutor js = ((JavascriptExecutor) driver);
		String jsScript = "return document.querySelector(\"#userName\").shadowRoot.querySelector(\"#app2\").shadowRoot.querySelector(\"#pizza\")";
		WebElement pizza = (WebElement)js.executeScript(jsScript);
		pizza.sendKeys("Veg Pizza");
		
	}

}
