package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailsPage {
	
	//Constructor of the class
	//Identify the page elements which you want to interact
	//What action we want to perform on the page
	WebDriver driver;
	public ProductDetailsPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText="Add to cart")
	WebElement addToCartButton;
	
	@FindBy(linkText="Cart")
	WebElement cartLink;
	
	public void clickAddToCartButton()
	{
		addToCartButton.click();
	}
	
	public void acceptAlert()
	{
		driver.switchTo().alert().accept();
	}
	
	public void clickCartLink()
	{
		cartLink.click();
	}
	
	
	
 
	

}
