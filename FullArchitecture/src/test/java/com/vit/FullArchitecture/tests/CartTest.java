package com.vit.FullArchitecture.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.vit.FullArchitecture.Base.BaseTest;
import com.vit.FullArchitecture.Utils.ExcelReader;
import com.vit.FullArchitecture.Utils.ScreenshotUtils;
import com.vit.FullArchitecture.pages.*;

public class CartTest extends BaseTest {

	@Test(dependsOnGroups="api")
	public void verifyCheckout() {

	    String firstname =
	            EcommerceAPITest.firstName;

	    String lastname =
	            EcommerceAPITest.lastname;

	    String postalcode =
	            EcommerceAPITest.postalCode;

	    LoginPage login =
	            new LoginPage(driver);
	    

	    login.login(
	            "standard_user",
	            "secret_sauce");

	    ProductPage product =
	            new ProductPage(driver);

	    product.addItems();

	    CartPage cart =
	            new CartPage(driver);

	    cart.openCart();

	    cart.checkout(
	            firstname,
	            lastname,
	            postalcode);

	    cart.finishOrder();

	    Assert.assertEquals(
	            cart.getSuccessMessage(),
	            "Thank you for your order!");

	    ScreenshotUtils.captureScreenshot(
	            driver,
	            "CheckoutSuccess");
	}
}
