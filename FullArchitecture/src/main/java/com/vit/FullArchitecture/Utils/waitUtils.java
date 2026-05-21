package com.vit.FullArchitecture.Utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class waitUtils {
	

	public static void waitForVisible(WebDriver driver, WebElement element, int timeOut) {
		
		// waitUtils.waitForVisible(driver,element,implicit)
		// TODO Auto-generated method stub
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.visibilityOf(element));
		
	}
}
