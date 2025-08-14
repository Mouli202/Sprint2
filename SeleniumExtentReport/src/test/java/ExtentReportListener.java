import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportListener implements ITestListener {
    
    // Create global variables for ExtentReports and ExtentTest
    private ExtentReports extent;
    private ExtentTest test;
    
    public ExtentReportListener() {
        // Default constructor
    }
    
    // Implement the methods as per the description

    @Override
    public void onStart(ITestContext context) {
        // Set up the ExtentSparkReporter to specify the location of the report with the file name 'extentReport.html'
        // Config the Title, Report name and Theme of the report
        // Initialize ExtentReports object
        
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("extentReport.html");
        sparkReporter.config().setDocumentTitle("Customer Registration Report");
        sparkReporter.config().setReportName("TestNG Extent Report");
        sparkReporter.config().setTheme(Theme.DARK);
        
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Tester","QA Engineer");
        extent.setSystemInfo("Environment", "QA");
 
    }

    @Override
    public void onTestStart(ITestResult result) {
        // Create a test case in Extent Report
        test = extent.createTest(result.getMethod().getMethodName());
        test.log(Status.INFO, "Test started: " + result.getMethod().getMethodName());
 
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        // Log a passed test
        test.log(Status.PASS, "Test Passed: " + result.getMethod().getMethodName());
       
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // Log a failed test
        test.log(Status.FAIL, "Test Failed: " + result.getMethod().getMethodName());
        test.log(Status.FAIL, result.getThrowable());
       
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        // Log a skipped test
        test.log(Status.SKIP, "Test Skipped: " + result.getMethod().getMethodName());
        
    }

    @Override
    public void onFinish(ITestContext context) {
        // Generate the report when all the tests are completed
       extent.flush();
    }

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		test.log(Status.WARNING, "Test failed but within success percentage: " + result.getMethod().getMethodName());
		
	}
}
