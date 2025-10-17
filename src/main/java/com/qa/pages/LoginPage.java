package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends TestBase{
	
	
	
	@FindBy(id="login1")
	WebElement usernameTxtbox;
	
	@FindBy(id="password")
	WebElement passwrdTxtbox;
	
	@FindBy(name="proceed")
	WebElement submitBtn;
	
	
	

	
     public LoginPage() {
    	 PageFactory.initElements(driver, this);
	
}
     
     public void signInprocess(String userName, String passwrd) throws InterruptedException {
    	 Thread.sleep(10);
    	 usernameTxtbox.sendKeys(userName);
    	 passwrdTxtbox.sendKeys(passwrd);
    	 submitBtn.click();
     }

}
