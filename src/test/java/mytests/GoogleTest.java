package mytests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class GoogleTest extends BaseTest{
	
	@Parameters({"url"})
	@BeforeClass
	public void setUrl(String url) {
		driver.get(url);
	}

	@Test(description = "checking google home page title...")
	public void googleTitleTest() {
		String title = driver.getTitle();
		System.out.println("Home page title: " + title);
		Assert.assertEquals(title, "Google", "===TITLE NOT MATCHED===");
	}

	@Test(description = "checking google page URL...")
	public void googlePageURLTest() {
		String url = driver.getCurrentUrl();
		System.out.println("Current URL: " + url);
		String p1 = "google";
		Assert.assertTrue(url.contains(p1), "===URL IS NOT MATCHED===");
	}

}
