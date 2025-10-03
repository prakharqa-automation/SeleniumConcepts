package testNGSessions;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class OpenCartLoginTest {
	WebDriver driver;
	
	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
	}
	
	@Test(description = "checking login page title...")
	public void loginPageTitleTest() {
		String title = driver.getTitle();
		System.out.println("Page title: "+title);
		Assert.assertEquals(title, "Account Login","===TITLE NOT MATCHED===");
	}
	
	@Test(description = "checking login page URL...")
	public void loginPageURLTest() {
		String url = driver.getCurrentUrl();
		System.out.println("Current URL: "+url);
		String p1 = "route=account/login";
		//String p2 = "prakhar";
		Assert.assertTrue(url.contains(p1),"===URL IS NOT MATCHED===");
	}
	
	@Test(description = "checking logo is present on the page...")
	public void loginPageLogoTest() {
		boolean flag = driver.findElement(By.cssSelector("img.img-responsive")).isDisplayed();
		Assert.assertEquals(flag, true,"===lOGO IS MISSING===");
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}
}
