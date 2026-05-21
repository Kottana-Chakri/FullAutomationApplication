package com.vit.FullArchitecture.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

import org.openqa.selenium.support.ui.*;

public class RemoveItemPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(css="button[data-test^='remove-']")
    WebElement removeButton;

    public RemoveItemPage(WebDriver driver){

        this.driver=driver;

        wait=new WebDriverWait(
                driver,
                Duration.ofSeconds(10));

        PageFactory.initElements(driver,this);
    }

    public void removeItem(){

        wait.until(
                ExpectedConditions
                .elementToBeClickable(removeButton));

        removeButton.click();

    }
}