package mytests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class OpenCartLoginTest extends BaseTest {
	@Parameters({ "url" })
	@BeforeClass
	public void setUrl(String url) {
		driver.get(url);
	}

	@Test(description = "checking openCart login page title...")
	public void loginPageTitleTest() {
		String title = driver.getTitle();
		System.out.println("Page title: " + title);
		Assert.assertEquals(title, "Account Login", "===TITLE NOT MATCHED===");
	}

	@Test(description = "checking openCart login page URL...")
	public void loginPageURLTest() {
		String url = driver.getCurrentUrl();
		System.out.println("Current URL: " + url);
		String p1 = "route=account/login";
		Assert.assertTrue(url.contains(p1), "===URL IS NOT MATCHED===");
	}

	@Test(description = "checking openCart logo is present on the page...")
	public void loginPageLogoTest() {
		boolean flag = driver.findElement(By.cssSelector("img.img-responsive")).isDisplayed();
		Assert.assertEquals(flag, true, "===lOGO IS MISSING===");
	}

}
