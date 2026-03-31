package tests;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.qa.factory.DriverFactory;
import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;

public class BaseTest {
	
	//Driver
	protected WebDriver driver;	
	protected Properties prop;
	
	//Driver Factory
	DriverFactory df;
	
	//Page Classes
	public LoginPage loginPage;
	public HomePage homePage;
	
	@BeforeTest
	public void setup() {
		
		df =new DriverFactory();
		prop =df.initProp();
		
		
		
		driver=df.initDriver(prop);		
		loginPage=new LoginPage(driver);
		
		
	}
	
	@AfterTest
	public void teatDown() {
		driver.quit();
	}

}
