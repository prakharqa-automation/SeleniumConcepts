package testNGSessions;

import org.testng.annotations.Test;

public class PriorityConcept {
	
	@Test(priority=1, description = "search for product") 
	public void searchTest() {
		System.out.println("search test");
	}
	
	@Test(priority=2, description = "add to cart test")
	public void addToCarTest() {
		System.out.println("add to cart test");
	}
	
	@Test(priority=3, description = "checkout test")
	public void checkoutTest() {
		System.out.println("checkout test");
	}
	
	@Test(priority=4, description = "payment test")
	public void paymentTest() {
		System.out.println("payment test");
	}
	
	@Test(priority=5, description = "order test")
	public void orderTest() {
		System.out.println("order test");
	}
}
