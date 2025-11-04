package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	// Identify the page elements which you want to interact
	// What action we want to perform on the page
	// Constructor of the class

	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}

	@FindBy(linkText = "Samsung galaxy s6")
	WebElement product;

	public void clickProduct() {
		product.click();
	}

}
