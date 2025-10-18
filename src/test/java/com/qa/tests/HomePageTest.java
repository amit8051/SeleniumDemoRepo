package com.qa.tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.pages.HomePage;
import com.qa.pages.SignUpPage;
import com.qa.pages.TestBase;

public class HomePageTest extends TestBase {
	HomePage hp;

	public HomePageTest() {
		super();  //calls super class constructor in parent Test base class
	}
	
	@BeforeMethod
	public void setup() {
		initialization();
		hp = new HomePage();
		
	}
	@Test(priority=1)
	public void signupbtnclickSuccess() throws InterruptedException {
		hp.clicksignupbtn();
		Thread.sleep(20);
		System.out.println(driver.getTitle());
	String title=driver.getTitle();
		Assert.assertEquals(title, "Rediffmail Free Unlimited Storage");
		System.out.println("just checking");
		
	}
	
	@AfterMethod
	public void teardown() {
		driver.quit();
		driver.close();
		
	}

}
