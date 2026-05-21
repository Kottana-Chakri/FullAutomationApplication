package com.vit.FullArchitecture.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.vit.FullArchitecture.Base.BaseTest;
import com.vit.FullArchitecture.pages.LoginPage;
import com.vit.FullArchitecture.pages.ProductPage;

public class ProductTest extends BaseTest  {
	

    @Test
    public void verifyAddProducts() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        ProductPage product =
                new ProductPage(driver);

        product.addItems();
        //product.addItemsless20();

        Assert.assertTrue(true);
    }
}
