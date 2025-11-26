package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.base.TestBase;

public class HomePage extends TestBase{
	
	HomePage homepage;
    LoginPage loginpage;
    
    @FindBy(xpath="//div[@class='post-header']/h1[@class='post-title']")
    WebElement homepagelabel;
	
	

	@FindBy(xpath="//div[@class='post-content']/p[2]")
	WebElement starttext;
	
	public HomePage()
	{
		PageFactory.initElements(driver, this);
	}
	
	 public String  validatehomepagelabel()
	 {
		 return homepagelabel.getText();
	 }
	 
	 public String validatestartText()
	 {
		 return starttext.getText();
	 }
	 
}
