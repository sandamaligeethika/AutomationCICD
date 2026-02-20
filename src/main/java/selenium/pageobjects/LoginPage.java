package selenium.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import selenium.abstract_components.AbstractComponent;

public class LoginPage extends AbstractComponent{

	WebDriver driver;
	
	
	public LoginPage(WebDriver driver) {
		//invoke parent's constructor
		super(driver);
		this.driver=driver;

		
		//pass the class's driver object as 'this'; as the driver scope is within the constructor, findby need to know what is the driver.
		PageFactory.initElements(driver, this);
	}
	
	
	
	
	@FindBy(id="userEmail")
	WebElement email;
	
	@FindBy(id="userPassword")
	WebElement password;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;


	public ProductCatalogue loginApplication(String email, String password) {
		this.email.sendKeys(email);
		this.password.sendKeys(password);
		submit.click();

		
		//to reduce the creation of new objects, used this way
		return new ProductCatalogue(driver);
	}
	
	public String getErrorMessage() {
		
		//grab the error message text, but this takes some time to load so wait
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}

	

}
