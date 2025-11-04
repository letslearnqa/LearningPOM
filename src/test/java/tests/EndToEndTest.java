package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import base.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.CartPage;
import pages.HomePage;
import pages.ProductDetailsPage;

public class EndToEndTest extends BaseTest{
  	
 
  @Test
  public void HomePageTest() throws InterruptedException {
	  
	  	  
	  HomePage homepage = new HomePage(driver);
	  homepage.clickProduct();
	  
	  ProductDetailsPage productdetails = new ProductDetailsPage(driver);
	  productdetails.clickAddToCartButton();
	  Thread.sleep(3000);
	  productdetails.acceptAlert();
	  productdetails.clickCartLink();
	  
	  CartPage cartpage = new CartPage(driver);
	  cartpage.clickPlaceOrderButon();
	  cartpage.clickpurchase();
	  
  }
}
