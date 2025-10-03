package testNGSessions;

import org.testng.annotations.Test;

public class CRUDTest {
	
	public int addUser() {
		return 123;
	}
	

	public String getUser(int uid) {
		return "user info for "+uid;
	}
	

	public String updateUser(int uid) {
		return "updated user info for "+uid;
	}
	

	public String deleteUser(int uid) {
		return uid+" user is deleted";
	}
	
	@Test
	public void addUserTest() {
		addUser();
	}
	
	@Test
	public void getUserTest() {
		int uid = addUser();
		String userInfo = getUser(uid);
		System.out.println("User info: "+userInfo);
	}
	
	@Test
	public void updateUserTest() {
		int uid = addUser();
		String userInfo = updateUser(uid);
		System.out.println(userInfo);
		String updatedUId = getUser(uid);
		System.out.println(updatedUId);
	}
	
	@Test
	public void deleteUserTest() {
		int uid = addUser();
		String deletedUser = deleteUser(uid);
		System.out.println(deletedUser);
	}
	
}
