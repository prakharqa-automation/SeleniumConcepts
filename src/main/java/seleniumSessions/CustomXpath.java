package seleniumSessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CustomXpath {
	
	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(4000);
		String name = "Jordan.Mathews";
		selectUserName(name);
		
		System.out.println(getUserData(name));
	}
	
	public static void selectUserName(String userName) {
		driver.findElement
		(By.xpath("//a[text()='"+userName+"']/ancestor::tr//input[@type='checkbox']"))
			.click();
	}
	
	public static List<String> getUserData(String userName) {
		List<WebElement> userDataList =
				driver.findElements(By.xpath("//a[text()='"+userName+"']/parent::td/following-sibling::td"));
		
		List<String> dataList = new ArrayList<String>();
		
		for(WebElement e: userDataList) {
			String text = e.getText();
			dataList.add(text);
		}
		
		return dataList;
	}
}
