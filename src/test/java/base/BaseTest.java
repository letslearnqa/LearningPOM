package base;

import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import io.github.bonigarcia.wdm.WebDriverManager;
import utility.BrowserFactory;
import utility.ConfigReader;
import utility.ExtentReportManager;

public class BaseTest {
	
	protected WebDriver driver;
	protected ExtentTest test;
	
	@BeforeSuite
	public void startReport() 
	{
		ExtentReportManager.getExtentReport();
		
	}
	
	@BeforeMethod
	public void createTest(Method method) 
	{
		test = ExtentReportManager.startTest(method.getName());
	}
	
	@AfterMethod
    public void tearDown(ITestResult result) 
	{
		if (result.getStatus() == ITestResult.SUCCESS) 
        {
           
            test.log(Status.PASS, result.getName() + " is passed");
           
        }
		
        if (ITestResult.FAILURE == result.getStatus()) 
        {
            
            test.log(Status.FAIL, result.getName() + " is failed");
            
        }
    }
	
	@BeforeClass
	public void setup() throws IOException
	{
		  ConfigReader.readConfig();
		  //driver = BrowserFactory.initbrowser("chrome");
		  driver = BrowserFactory.initbrowser(ConfigReader.getPropertyValue("Browser"));
		  
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		  
		  //driver.get("https://demoblaze.com/index.html");
		  
		  
		  driver.get(ConfigReader.getPropertyValue("URL"));
		  
		  
	}
	
	
	@AfterSuite
    public void endReport() 
    {
        ExtentReportManager.flushReport();
    }
	
	

}
