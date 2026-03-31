package com.qa.factory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.qa.exceptionhandle.BrowserException;

public class DriverFactory {
	
	WebDriver driver;
	Properties prop;
	
	public WebDriver initDriver(Properties prop) {
		
		String browserName=prop.getProperty("browser").trim();
		System.out.println("Browser Name is: "+browserName);
		
		switch(browserName.toLowerCase()) {
		case"chrome":
			
			driver=new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
			
		case "safari":
			driver =new SafariDriver();
			break;
		default:
			System.out.println("Please pass the correct browser name: "+browserName);
			throw new BrowserException("Please pass the correct browser name: "+browserName);
			
		}
		
		driver=new ChromeDriver();
		//driver.get("https://www.google.com/");
		
		return driver;
		
		
	}
	
	
public Properties initProp() {
	
	prop = new Properties();
	
	FileInputStream fis=null;
	try {
		fis = new FileInputStream(".src/test/resources/config.properties");
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
		try {
			prop.load(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		return prop;
		
		
	}
	

}
