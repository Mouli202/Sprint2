import java.io.File;
import java.util.List;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.openqa.selenium.WebDriver;
import org.testng.TestNG;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.collections.Lists;

//@Listeners(FeatureTest.class) Do not remove this line
public class TestCustomerRegistration extends DriverSetup{

    public static WebDriver driver;
    public static String baseUrl = "https://webapps.tekstac.com/CustomerRegistration_4284/";
    private static CustomerRegistrationPage customer;
    private static String resultTxt;
    
    public static String getResultTxt() {
		return resultTxt;
	}

	public static void setResultTxt(String resultTxt) {
		TestCustomerRegistration.resultTxt = resultTxt;
	}
  
  
    //Apply the required annotation
    @BeforeClass
    public WebDriver setUp() {
        // Invoke the getDriver() method from the DriverSetup File
        // Store it in static variable 'driver', navigate to the base url using get method
        driver = getDriver();
        driver.get(baseUrl);
        //DO NO CHANGE THE BELOW OBJECT CREATION LINE	
        customer = new CustomerRegistrationPage(driver);
		return driver;
    }

     //Apply the required annotation
    @DataProvider(name="testNGData")
    public Object[][] testNGData() {
        // Do not change the values
        return new Object[][] { { "Jeny Doe", "8544338974", "20-07-1998", "Female", "London" } };
    }

    //Apply the required annotation
    @Test(dataProvider="testNGData")
    public void enterData(String name, String mobileNo, String dob, String gender, String address) throws InterruptedException {
        
    	//Using 'customer' call the method 'setName' and pass the 'name' value read 
    	customer.setName(name);
		//Using 'customer' call the method 'setMobileNumber' and pass the 'mobileNo' value
		customer.setMobileNumber(mobileNo);
		//Using 'customer' call the method 'setDOB' and pass the 'dob' value 
		customer.setDOB(dob);
		//Using 'customer' call the method 'setGender' and pass the 'gender' value
		customer.setGender(gender);
		//Using 'customer' call the method 'setAddress' and pass the 'address' value
		customer.setAddress(address);
		//Using 'customer' call the method 'clickSubmitButton' 
		customer.clickSubmitButton();
    	
    }

   //Apply the required annotation
   @Test
    public void formValidationTest() {
        // Using 'customer' invoke the method 'getResult' and get the registration message. 
	    // Store it in the static variable 'resultTxt' 
	    resultTxt = customer.getResult();
	
    }
    
    //Do not Modify This code.
 public static void main(String[] args) {
        try {
            TestNG testng = new TestNG();
            List<String> suites = Lists.newArrayList();
            suites.add("testng.xml");
            testng.setTestSuites(suites);
            testng.run();

            String reportPath = System.getProperty("user.dir") + File.separator + "extentReport.html";
            File reportFile = new File(reportPath);

            if (!reportFile.exists()) {
                System.out.println("Extent Report HTML file not found!");
                return;
            }

            Document doc = Jsoup.parse(reportFile, "UTF-8");
            String content = doc.html();

            System.out.println("=== Extent Report HTML Content ===");
            System.out.println(content);
            System.out.println("\n\n");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}