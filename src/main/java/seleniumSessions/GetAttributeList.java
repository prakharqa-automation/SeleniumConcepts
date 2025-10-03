package seleniumSessions;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GetAttributeList {

	public static void main(String[] args) {
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.launchBrowser("chrome");
		ElementUtil eu = new ElementUtil(driver);

		br.launchURL("https://www.flipkart.com/");

		By images = By.tagName("img");
		By links = By.tagName("a");

//		List<WebElement> imageList = eu.getElements(images);
//		int nullSrcValue = 0;
//		int notNullSrcValue = 0;
//		for (WebElement e : imageList) {
//			if (e.getAttribute("src") != null) {
//				notNullSrcValue++;
//				System.out.println(e.getAttribute("src"));
//			}else {
//				nullSrcValue++;
//			}
//		}
//		
//		System.out.println("Not null src value: "+notNullSrcValue);
//		System.out.println("Null src value: "+nullSrcValue);
		
		
		eu.getElementAttributeListNotNull(images, "src");
		
		System.out.println("----------");
		eu.getElementAttributeListNotNull(images, "alt");
		
		System.out.println("----------");
		eu.getElementAttributeListNotNull(images, "style");
		
		System.out.println("----------");
		eu.getElementAttributeListNotNull(links, "href");
		
		System.out.println("----------");
		eu.getElementAttributeListNotNull(links, "title");
		
		br.quitBrowser();
	}

}
