package com.vit.FullArchitecture.Base;
import com.vit.FullArchitecture.Utils.ConfigReader;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	protected WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		com.vit.FullArchitecture.Utils.ConfigReader.loadConfig();
		String browser=ConfigReader.getProperty("browser");
		String url=ConfigReader.getProperty("url");
		int implicitWait=Integer.parseInt(ConfigReader.getProperty("implicitwait"));
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--guest");
		if(browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver(options);
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
		driver.get(url);
	}
	
	@AfterMethod
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}
	
	public WebDriver getDriver() {
		return driver;
	}
}
