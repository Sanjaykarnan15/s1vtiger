package pratice;

import org.testng.annotations.Test;

public class TestNGpratice {
	@Test(priority=1,invocationCount = 2)
	public void createuser() {
		System.out.println("user created");
	}
	@Test(priority=3,dependsOnMethods ={"createuser","deleteUser"})
	public void modifyUser() {
		System.out.println("user modifier");
	}
	@Test(priority=2)
	public void deleteUser() {
		System.out.println("deleted");

	}

}
