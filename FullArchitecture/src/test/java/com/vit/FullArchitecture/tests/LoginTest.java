package com.vit.FullArchitecture.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.vit.FullArchitecture.Base.BaseTest;
import com.vit.FullArchitecture.Listeners.TestListener;
import com.vit.FullArchitecture.Utils.ExcelReader;
import com.vit.FullArchitecture.pages.LoginPage;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest {

    @DataProvider(name="loginData")
    public Object[][] getData(){

        return ExcelReader.getExcelData(
                "testdata1.xlsx",
                "Sheet2");
    }

    @Test(dataProvider="loginData")
    public void verifyLogin(
            String username,
            String password,
            String expectedResult){

        LoginPage login =
                new LoginPage(driver);

        login.login(
                username,
                password);

        if(expectedResult.equalsIgnoreCase("valid")){

            Assert.assertEquals(
                    login.getProductsTitle(),
                    "Products");

        }
        else{

            Assert.assertTrue(
                    login.getErrorMessage()
                    .contains("Epic sadface"));
        }
    }
}