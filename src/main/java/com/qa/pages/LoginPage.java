package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.base.TestBase;

public class LoginPage extends TestBase{
	
	@FindBy(xpath="//input[@id='username']")
	WebElement username;
	
	@FindBy(xpath="//input[@id='password']")
   WebElement password;
	@FindBy(xpath="//button[@id='submit']")
	WebElement loginbutton;
	
	
	
	public LoginPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	

  public LoginsuccessPage login(String eusername, String epassword)
  {
     username.sendKeys(eusername);
     password.sendKeys(epassword);
     loginbutton.click();
     return new LoginsuccessPage();
     
  }
  
 


 
}
