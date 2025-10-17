package com.qa.tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.pages.HomePage;
import com.qa.pages.SignUpPage;
import com.qa.pages.TestBase;

public class SignUpPageTest extends TestBase {
	
	
	SignUpPage sp;
	
	public SignUpPageTest() {
		super();
	}
	
	
	
	@BeforeMethod
	public void setup() throws InterruptedException {
		initialization();
		HomePage hp= new HomePage();
		hp.clicksignupbtn();
		Thread.sleep(5);
		sp = new SignUpPage();
	
		
	}
	
	@Test(priority=2)
	public void setname() throws InterruptedException {
		System.out.println("----------------------------in set name method1");
		System.out.println("----------------------------in set name method2");
		sp.signUpDetails();
		sp.dropdwnselect("26","JAN", "1997");
		sp.selectGender();
		sp.dropdwncountryandcity("India","Delhi");
		sp.recovrymail(); 
		sp.mobileNumberset();
		sp.submit();
	}
	

}
