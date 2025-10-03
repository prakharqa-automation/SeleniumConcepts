package mytests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class OrangeHRMTest extends BaseTest{

	@Parameters({"url"})
	@BeforeClass
	public void setUrl(String url) {
		driver.get(url);
	}

	@Test(description = "checking orange hrm home page title...")
	public void orangeHRMTitleTest() {
		String title = driver.getTitle();
		System.out.println("Home page title: " + title);
		Assert.assertEquals(title, "30-Day Advanced Free Trial | HR Software | HRMS | OrangeHRM", "===TITLE NOT MATCHED===");
	}

	@Test(description = "checking orange hrm page URL...")
	public void orangeHRMPageURLTest() {
		String url = driver.getCurrentUrl();
		System.out.println("Current URL: " + url);
		String p1 = "orange";
		Assert.assertTrue(url.contains(p1), "===URL IS NOT MATCHED===");
	}
}
