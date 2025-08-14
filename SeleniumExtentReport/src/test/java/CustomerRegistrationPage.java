import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class CustomerRegistrationPage {
	public static WebDriver driver;

	//Constructors are already given. If required, you can add more code into it but do NOT remove the existing code.
	public CustomerRegistrationPage(){}

	public CustomerRegistrationPage(WebDriver driver){
		this.driver= driver;
	
	}      
   public void setName(String name) {
    	// Locate the WebElement corresponding to 'Name' using specific locators.                                                    
        // Using sendKeys() method, fill WebElement 'Name' with 'name'
        WebElement nameField = driver.findElement(By.id("name"));
        nameField.sendKeys(name);
    }
    
    public void setMobileNumber(String mobileNumber) {
    	// Locate the WebElement corresponding to 'Mobile No' using specific locators.                                                    
        // Using sendKeys() method, fill WebElement 'Mobile No' with 'mobile'
        WebElement mobileField = driver.findElement(By.id("mobile"));
        mobileField.sendKeys(mobileNumber);
    }
    
    public void setDOB(String dob) {
    	// Locate the WebElement corresponding to 'DOB' using specific locators.                                                    
        // Using sendKeys() method, fill WebElement 'DOB' with 'dob'
        WebElement dobField = driver.findElement(By.id("dob"));
        dobField.sendKeys(dob);
    }
    
    public void setGender(String gender) {
    	// Locate the WebElement radio button corresponding to 'Gender' using specific locators.
    	// If the gender is "Male", it clicks on the corresponding radio button. If the gender is "Female", it clicks on the female radio button.
        if(gender.equalsIgnoreCase("Male")){
            driver.findElement(By.id("male")).click();
        }
        else if(gender.equalsIgnoreCase("Female")){
            driver.findElement(By.id("female")).click();
        }
    }

    public void setAddress(String address) {
    	// Locate the WebElement corresponding to 'Address' using specific locators.                                                    
        // Using sendKeys() method, fill WebElement 'Address' with 'address'
        WebElement addressField = driver.findElement(By.id("address"));
        addressField.sendKeys(address);
    }
     
    public void clickSubmitButton() {
    	// Locate the Web Element corresponding to the 'Register' (Button) using specific locators.
        // Click the 'Register' button
        WebElement registerButton = driver.findElement(By.id("register"));
        registerButton.click();
    }

	public String getResult() {
		// Locate the WebElement displaying the resultant message after registration and return it
		// use getText() to get the registration message
		WebElement resultText = driver.findElement(By.id("errorMessage"));
		
		return resultText.getText();		 		 
	}
	
}