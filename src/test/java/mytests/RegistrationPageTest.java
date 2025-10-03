package mytests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class RegistrationPageTest extends BaseTest {
	
	public static String getRandomEmailId() {
		String emailId = "opencart"+System.currentTimeMillis()+"@openmail.com";
		return emailId;
	}
	
	@Parameters({ "url" })
	@BeforeClass
	public void setUrl(String url)  throws InterruptedException{
		driver.get(url);
		Thread.sleep(5000);
		driver.switchTo().alert().accept();
	}
	
	@DataProvider
	public Object[][] getRegistrationTestData() {
		return new Object[][] {
			{"Charlie","chapline V","9876543217","SELENIUM@123"},
			{"Amit","chapline VI","9876543217","SELENIUM@123"},
			{"Shane","chapline VII","9876543217","SELENIUM@123"},
			{"Matt","chapline VIII","9876543217","SELENIUM@123"}
		};
	}
	
	@Test(dataProvider = "getRegistrationTestData")
	public void registerTest(String firstname, String lastname, String telephone, String password) throws InterruptedException {
		Thread.sleep(2000);
			driver.findElement(By.id("input-firstname")).sendKeys(firstname);
			driver.findElement(By.id("input-lastname")).sendKeys(lastname);
			driver.findElement(By.id("input-email")).sendKeys(RegistrationPageTest.getRandomEmailId());
			driver.findElement(By.id("input-telephone")).sendKeys(telephone);
			driver.findElement(By.id("input-password")).sendKeys(password);
			driver.findElement(By.id("input-confirm")).sendKeys(password);

			driver.findElement(By.name("agree")).click();

			driver.findElement(By.xpath("//input[@value='Continue']")).click();

			String text = driver.findElement(By.xpath("//div[@id='content']/h1")).getText();
			System.out.println(text);
			Assert.assertEquals(text, "Your Account Has Been Created!");

			driver.findElement(By.linkText("Logout")).click();
			driver.findElement(By.linkText("Register")).click();
	}
}
