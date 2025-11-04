package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserFactory {
	
	
	public static WebDriver initbrowser(String browser)
	{
		
		WebDriver driver;
	    
        switch (browser) {
        
            case "firefox":
            	WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "edge":
            	WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            default:
            	WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
		
	    }
        
    return driver;	
	

}
	
}
