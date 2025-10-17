package com.qa.pages;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;

import com.qa.utils.TestUtils;

public class TestBase {
	
	public static WebDriver driver;
	public static Properties prop;
	
	
	public TestBase(){
		
		try {
			
			prop = new Properties();
			FileInputStream ip = new FileInputStream("C:/Users/amitr/eclipse-workspace/SeleniumPractice"
					+ "/src/main/java/com/qa/config/config.properties");
			prop.load(ip);
		} catch(FileNotFoundException e) {
			e.printStackTrace();
		} catch(IOException e) {
			e.printStackTrace();
		}
		
		
	
}
	
	public static void initialization() {
		
		
		String browserName=prop.getProperty("browser");
		if(browserName.equals("chrome")) {
		driver = new ChromeDriver();	
			
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestUtils.PAGE_LOAD_TIMEOUT));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestUtils.IMPILICT_WAIT));
		driver.get(prop.getProperty("url"));
		}
	}
	@AfterMethod
	public void teardown() {
		driver.quit();
		
	}
}
