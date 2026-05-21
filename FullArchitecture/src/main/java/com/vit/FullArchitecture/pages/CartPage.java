package com.vit.FullArchitecture.pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(className="shopping_cart_link")
    WebElement cartLink;

    @FindBy(id="checkout")
    WebElement checkoutBtn;

    @FindBy(id="first-name")
    WebElement firstName;

    @FindBy(id="last-name")
    WebElement lastName;

    @FindBy(id="postal-code")
    WebElement postalCode;

    @FindBy(id="continue")
    WebElement continueBtn;

    @FindBy(id="finish")
    WebElement finishBtn;

    @FindBy(className="complete-header")
    WebElement successMsg;

    public CartPage(WebDriver driver){

        this.driver=driver;

        wait=new WebDriverWait(
                driver,
                Duration.ofSeconds(10));

        PageFactory.initElements(driver,this);
    }

    public void openCart(){

        cartLink.click();

    }

    public void checkout(String f,String l,String p){

        checkoutBtn.click();

        firstName.sendKeys(f);

        lastName.sendKeys(l);

        postalCode.sendKeys(p);

        continueBtn.click();

    }

    public void finishOrder(){

        finishBtn.click();

    }

    public String getSuccessMessage(){

        return wait.until(
                ExpectedConditions
                .visibilityOf(successMsg))
                .getText();
    }

}