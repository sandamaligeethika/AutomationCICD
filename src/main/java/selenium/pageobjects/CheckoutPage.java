package selenium.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import selenium.abstract_components.AbstractComponent;

public class CheckoutPage extends AbstractComponent{

	WebDriver driver;
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement selectedCountry;
	
	@FindBy(xpath="//button[contains(@class,'ta-item')][2]")
	WebElement secondCountryInTheList;
	
	@FindBy(className="action__submit")
	WebElement placeOrderButton;
	
	By countrySuggestions =By.cssSelector(".ta-results");

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		
		PageFactory.initElements(driver, this);
	}


	public void selectCountryAndPlaceOrder(String country) {
		Actions action = new Actions(driver);
		action.sendKeys(selectedCountry, country).build()
				.perform();
		
		waitForElementToAppear(countrySuggestions);
		
		secondCountryInTheList.click();
	
	}
	
	public ConfirmationPage goToConfirmation() {
		placeOrderButton.click();
		return new ConfirmationPage(driver);
	}
}
