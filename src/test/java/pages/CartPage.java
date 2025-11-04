package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	
	
	WebDriver driver;
	public CartPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//button[text()='Place Order']")
	WebElement placeOrderButton;
	
	@FindBy(id="name")
	WebElement namefield;
	
	@FindBy(id="country")
	WebElement countryfield;
	
	@FindBy(id="city")
	WebElement cityfield;
	
	@FindBy(id="card")
	WebElement cardfield;
	
	@FindBy(id="month")
	WebElement monthfield;
	
	@FindBy(id="year")
	WebElement yearfield;
	
	@FindBy(xpath="//button[text()='Purchase']")
	WebElement purchaseButton;
	
	
	
	public void clickPlaceOrderButon()
	{
		placeOrderButton.click();
		
	}
	
	public void clickpurchase()
	{
		namefield.sendKeys("amit");
		countryfield.sendKeys("USA");
		cityfield.sendKeys("Mohali");
		cardfield.sendKeys("4111111111111111");
		monthfield.sendKeys("10");
		yearfield.sendKeys("2026");
		purchaseButton.click();		
		
	}
	
	

}
