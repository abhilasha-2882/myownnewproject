package com.qa.base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class TestBase {
	
	public static Properties prop;
	public static WebDriver driver;
	
	public TestBase()
	{
		try {
		
		prop=new Properties();
		FileInputStream ip=new FileInputStream("C:\\Users\\Abhilasha\\eclipse-workspace\\Myownnewproject\\src"
				+ "\\main\\java\\com\\qa\\config\\config.properties");
		prop.load(ip);
		}
		catch(FileNotFoundException e)
		{
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	public static void initialization()
	{
		String browserName=prop.getProperty("browser");
		if(browserName.equals("chrome"))
		{
			//System.setProperty("webdriver.chrome.driver", "C\\chromedriver.exe");
           WebDriverManager.chromedriver().setup();
		    driver=new ChromeDriver();
		}

		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
		driver.get(prop.getProperty("url"));
		   
		   
	
		
	}
	
}
