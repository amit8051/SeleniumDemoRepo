package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class SignUpPage extends TestBase {
	
	@FindBy(xpath="//input[@placeholder='Enter your full name']")
	WebElement nameTxtbox;
	
	@FindBy(xpath="//input[@placeholder='Enter Rediffmail ID']")
	WebElement mailTxtbox;
	
	@FindBy(id="newpasswd")
	WebElement psswrd;
	
	@FindBy(id="newpasswd1")
	WebElement retypePsswrd;
	
	@FindBy(xpath="//img[@alt='Rediffmail']")
	WebElement logo;
	
	@FindBy(xpath="//select[@class='day']")
	WebElement drpdwnDay;
	
	@FindBy(xpath="//select[@class='middle month']")
	WebElement drpdwnMonth;
	
	@FindBy(xpath="//select[@class='year']")
	WebElement drpdwnYear;
	
	@FindBy(xpath="//input[@type='radio' and @value='m']")
	WebElement radioMale;
	
	@FindBy(id="country")
	WebElement drpdwnCountry;
	
	@FindBy(xpath="//div[@id='div_city']/descendant::select")
	WebElement drpdwnCity;
	
	@FindBy(xpath="//input[@type='text' and @id='mobno']")
	WebElement mobNo;
	
	@FindBy(xpath="//div[@class='recoveryEmail']/input")
	WebElement recoveryMail;
	
	@FindBy(id="Register")
	WebElement submitBtn;
	 
	@FindBy(xpath="//a[@title='Rediff Login']")
	WebElement signBtn;
	
	// initializing page objects/elements
	public SignUpPage() {
		PageFactory.initElements(driver, this);
	}
	//actions
	public String validatetitle() {
		return driver.getTitle();
	
		
	}
/*	
	public boolean validatelogo() {
		return logo.isDisplayed();
	}
	*/
	public void signUpDetails() {
		nameTxtbox.sendKeys("Amit");
		mailTxtbox.sendKeys("mail.com");
		psswrd.sendKeys("xyzabvc");
		retypePsswrd.sendKeys("xyabc");
		
	}
	
	public void dropdwnselect(String date, String month , String year) {
		//WebElement drpdwn = driver.findElement(By.className("day"));
		Select dropdown = new Select(drpdwnDay);
		dropdown.selectByVisibleText(date);
		Select dropdown1 = new Select(drpdwnMonth);
		dropdown1.selectByVisibleText(month);
		Select dropdown2 = new Select(drpdwnYear);
		dropdown2.selectByVisibleText(year);
	}
	
	public void selectGender() {
		radioMale.click();
	}
   public void dropdwncountryandcity(String country, String city) {
	   Select dropdown = new Select(drpdwnCountry);
		dropdown.selectByVisibleText(country);
		Select dropdown1 = new Select(drpdwnCity);
		dropdown1.selectByVisibleText(city);
	   
   }
   
   public void recovrymail() {
	   recoveryMail.sendKeys("abcXyz@gmail");
   } 
   
   public void mobileNumberset() throws InterruptedException {
	   mobNo.sendKeys("9999333390");
	   Thread.sleep(10000);
   }
    public void submit() throws InterruptedException {
    	
    	submitBtn.click();
    	Thread.sleep(2000);
    	
    }
    
    public void clickSignInbutton() {
    	signBtn.click();
    }
}
