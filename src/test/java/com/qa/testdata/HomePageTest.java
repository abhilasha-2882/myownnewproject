package com.qa.testdata;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.base.TestBase;
import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;
import com.qa.pages.LoginsuccessPage;

public class HomePageTest  extends TestBase{
	HomePage homepage;
	LoginPage loginpage;
	LoginsuccessPage loginsuccesspage;
	public HomePageTest()
	{
		super();
	}
	
	@BeforeMethod
	public void setUp()
	{
		initialization();
		
        loginpage=new LoginPage(); 
        loginsuccesspage=   loginpage.login("student", "Password123");
        homepage=   loginsuccesspage.clickonHomePage();
	}
	
	
	@Test(priority=1)
	public void validatehomepagelabelTest()
	{
		
 		Assert.assertEquals(homepage.validatehomepagelabel(), "Hello");
	}
	
	@Test(priority=2)
	public void validatestartTextTest()
	{
		Assert.assertEquals(homepage.validatestartText(), "I’m Dmitry Shyshkin, your guide on the path"
				+ " to a thriving QA career. Effortlessly master Selenium WebDriver and test automation to "
				+ "enhance your skills and increase your earnings.");
	}
	
	
  @AfterMethod
  public void tearDown()
  {
	  driver.quit();
  }
}
