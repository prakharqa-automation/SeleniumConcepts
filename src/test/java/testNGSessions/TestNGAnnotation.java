package testNGSessions;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGAnnotation {
	
	// 1
	@BeforeSuite
	public void connectWithDB() {
		System.out.println("BS -- connect with DB");
	}
	
	// 2
	@BeforeTest
	public void createUser() {
		System.out.println("BT -- create user");
	}
	
	// 3
	@BeforeClass
	public void launchBrowser() {
		System.out.println("BC -- browser launch");
	}
	
	// 4 //7 //10
	@BeforeMethod
	public void loginToApp() {
		System.out.println("BM -- login to app");
	}
	
	// 11
	@Test
	public void searchTest() {
		System.out.println("search test");
	}
	
	// 5
	@Test
	public void addToCarTest() {
		System.out.println("add to cart test");
	}
	
	// 8
	@Test
	public void checkoutTest() {
		System.out.println("checkout test");
	}
	
	// 6 //9 //12
	@AfterMethod
	public void logoutToApp() {
		System.out.println("AM -- logout to app");
	}
	
	// 13
	@AfterClass
	public void closeBrowser() {
		System.out.println("AC -- close browser");
	}
	
	// 14
	@AfterTest
	public void deleteUser() {
		System.out.println("AT -- delete user");
	}
	
	// 15
	@AfterSuite
	public void disConnectWithDB() {
		System.out.println("AS -- disconnect with DB");
	}
	
}
