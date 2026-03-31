package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTests extends BaseTest {
	
	@Test
	public void loginTest() {
		
		System.out.println("Login URL====="+loginPage.getLoginPageURL());
		String url=loginPage.getLoginPageURL();
		
		Assert.assertEquals(url, "https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
	}
	
	@Test
	public void getLoginPageTitle() {
		System.out.println("Page Title"+loginPage.getLoginPageTitle());
		
	}


}
