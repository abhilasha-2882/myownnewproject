package com.qa.testdata;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.base.TestBase;
import com.qa.pages.LoginPage;
import com.qa.pages.LoginsuccessPage;

public class LoginPageTest extends TestBase {
	LoginPage loginpage;
	LoginsuccessPage loginsuccesspage;
	
	LoginPageTest()
	{
		super();
	}
	@BeforeMethod
	public void setUp()
	{
	  initialization();	
	  loginpage=new LoginPage();
	//  loginsuccesspage=new LoginsuccessPage();
	}
    	
	@Test(priority=1)
	public void validateloginTest()
	{
		loginsuccesspage=loginpage.login("student","Password123");
		System.out.println(loginsuccesspage.getSuccessHeader());
		System.out.println(loginsuccesspage.getSuccessMessage());
        Assert.assertEquals(loginsuccesspage.getSuccessHeader(),"Logged In Successfully");
        Assert.assertEquals(loginsuccesspage.getSuccessMessage(),"Congratulations student. You successfully logged in!");
	}
    @Test(priority=2)
    public void validateLogoutButtonTest()
    {
		loginsuccesspage=loginpage.login("student","Password123");

    	Assert.assertTrue(loginsuccesspage.isLogoutButtonDisplayed());
    }
    @Test(priority=3)
    public void getcurrentUrlforSuccess()
    {
		loginsuccesspage=loginpage.login("student","Password123");

    	Assert.assertEquals(loginsuccesspage.getcurrentUrlforSuccess(),"https://practicetestautomation.com/logged-in-successfully/");
    }
	
    @AfterMethod
    public void tearDown()
    {
		driver.quit();
    }
    
}
