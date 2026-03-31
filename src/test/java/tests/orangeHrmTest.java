package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class orangeHrmTest {
	
	public static WebDriver driver;
	
	@Test
	public void titleTest() {
		 driver=new ChromeDriver();
		 
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String title= driver.getTitle();
		 Assert.assertEquals(title, "OrangeHRM");
		
	}

}
