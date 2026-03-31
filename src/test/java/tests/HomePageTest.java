package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.utils.AppConstants;

public class HomePageTest extends BaseTest {

	
	@BeforeClass
	public void homePageSetup() {
		homePage = loginPage.doLogin(prop.getProperty("username").trim(), prop.getProperty("password").trim());
	}

	@Test
	//Test case: verify home page title
	public void homePageTitleTest() {
		String homePageActTitle = homePage.getHomePageTitle();
		Assert.assertEquals(homePageActTitle, AppConstants.HOME_PAGE_TITLE);
	}

	@Test
	public void logoutLinkExistTest() {
		Assert.assertTrue(homePage.isLogoutLinkExist());
	}
}
