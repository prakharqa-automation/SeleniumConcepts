package testNGSessions;

import org.testng.annotations.Test;

public class ExpectedExceptionConcept {
	
	String name;
	
	@Test(priority=1, description = "search for product", expectedExceptions = {ArithmeticException.class, NullPointerException.class}) 
	public void searchTest() {
		System.out.println("search test");
		System.out.println("hello");
	}
}
