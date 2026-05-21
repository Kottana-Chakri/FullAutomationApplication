package com.vit.FullArchitecture.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.vit.FullArchitecture.Utils.waitUtils;

public class LoginPage {

    WebDriver driver;

    @FindBy(id="user-name")
    WebElement username;

    @FindBy(id="password")
    WebElement password;

    @FindBy(id="login-button")
    WebElement loginBtn;

    @FindBy(className="title")
    WebElement productTitle;

    @FindBy(css="h3[data-test='error']")
    WebElement errorMessage;

    public LoginPage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    public void login(String uname,String pwd){

        waitUtils.waitForVisible(driver,username,10);

        username.clear();
        username.sendKeys(uname);

        password.clear();
        password.sendKeys(pwd);

        loginBtn.click();
    }

    public String getProductsTitle(){
        return productTitle.getText();
    }

    public String getErrorMessage(){
        return errorMessage.getText();
    }
}