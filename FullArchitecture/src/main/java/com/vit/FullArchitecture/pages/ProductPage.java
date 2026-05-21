package com.vit.FullArchitecture.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

    WebDriver driver;

    @FindBy(id="add-to-cart-sauce-labs-backpack")
    WebElement item1;

    @FindBy(id="add-to-cart-sauce-labs-bike-light")
    WebElement item2;

    public ProductPage(WebDriver driver){

        this.driver=driver;
        PageFactory.initElements(driver,this);

    }

    public void addItems(){

        item1.click();
        item2.click();

    }
}
//
//package com.vit.FullArchitecture.pages;
//
//import java.util.List;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;
//
//public class ProductPage {
//
//    WebDriver driver;
//
//    public ProductPage(WebDriver driver){
//        this.driver = driver;
//        PageFactory.initElements(driver, this);
//    }
//
//    public void addItemsless20(){
//
//        List<WebElement> prices =driver.findElements(By.className("inventory_item_price"));
//
//        List<WebElement> addToCart =driver.findElements(By.xpath("//button[contains(text(),'Add to cart')]"));
//        for(int i=0; i<prices.size(); i++){
//
//            String priceText =prices.get(i).getText().replace("$","");
//            double price =Double.parseDouble(priceText);
//
//            if(price < 20){
//
//                addToCart.get(i).click();
//
//                System.out.println("Added product price: $" + price);
//            }
//        }
//    }
//}