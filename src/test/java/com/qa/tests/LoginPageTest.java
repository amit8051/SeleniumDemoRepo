package com.qa.tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;
import com.qa.pages.SignUpPage;
import com.qa.pages.TestBase;

public class LoginPageTest extends TestBase{
	LoginPage lp;
	
	public LoginPageTest() {
		super();
	}
	
	@BeforeMethod
	public void setup() throws InterruptedException {
		initialization();
		HomePage hp= new HomePage();
		SignUpPage sp = new SignUpPage();
		lp = new LoginPage();
		hp.clicksignupbtn();
		sp.clickSignInbutton();
	}
	
	@Test(priority=3)
	
	public void signInformFill() throws InterruptedException {
		lp.signInprocess("abcxyz","123456789098");
		Thread.sleep(5);
	}

}
