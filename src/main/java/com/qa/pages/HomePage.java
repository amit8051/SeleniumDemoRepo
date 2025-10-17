package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends TestBase {
	
	
	@FindBy(xpath ="//a[text()='Create Account']")
	WebElement signupBtn;
	
	
	public HomePage() {
		PageFactory.initElements(driver, this);
	}
    public void clicksignupbtn() throws InterruptedException {
    	Thread.sleep(5);
    	signupBtn.click();    	
 
    }
	
}
