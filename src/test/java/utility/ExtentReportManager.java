package utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
	
	private static ExtentReports extent;
    private static ExtentTest test;
    
    public static ExtentReports getExtentReport()
    {
    	String reportPath = "F:\\MyWorkSpace\\POM_Deepthi\\Reports\\TestReport.html";
    	extent = new ExtentReports();
    	ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
    	extent.attachReporter(sparkReporter);
		return extent;
    	
    }
    
    public  static ExtentTest startTest(String testName) {
    	
        test = getExtentReport().createTest(testName);
        return test;
    }
    
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
	

}
    
}
