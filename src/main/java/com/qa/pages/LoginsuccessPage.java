package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.base.TestBase;

public class LoginsuccessPage extends TestBase {

	
	@FindBy(xpath="//h1[contains(text(),'Logged In Successfully')]")
	WebElement loginlabel1;
	
	@FindBy(xpath="//div[@class='post-content']/p/strong[contains(text(),'Congratulations student. You successfully logged in!')]")
	WebElement loginlabel2;
	
	@FindBy(xpath="//a[contains(text(),'Log out')]")
	WebElement logoutbutton;
	@FindBy(xpath="//a[contains(text(),'Home')]")
	WebElement homelink;
	@FindBy(xpath="//a[contains(text(),'Practice')]")
	WebElement practicepagelink;
	@FindBy(xpath="//a[contains(text(),'Courses')]")
	WebElement coursePageLink;
	 public HomePage clickonHomePage()
	 {
	    homelink.click();
	    return new HomePage();
	 }
	 public PracticePage clickonPracticePage()
	 {
		 practicepagelink.click();
	    return new PracticePage();
	 }
	 public CoursePage clickonCoursePage()
	 {
		 coursePageLink.click();
	    return new CoursePage();
	    
	 }
	
	public LoginsuccessPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	public String getSuccessHeader()
	{
		return loginlabel1.getText();
		
	}
	
	public String getSuccessMessage()
	{
		return loginlabel2.getText();
		
	}
	
	public boolean isLogoutButtonDisplayed()
	{
		return logoutbutton.isDisplayed();
	}
   
	public String getcurrentUrlforSuccess()
	{
 	  return driver.getCurrentUrl();
    }
	
	
	
	
}