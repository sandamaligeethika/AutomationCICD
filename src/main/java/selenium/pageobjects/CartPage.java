package selenium.pageobjects;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

	WebDriver driver;

	@FindBy(xpath="//*[@class='cartSection']/h3")
	List<WebElement> cartList;
	
	@FindBy(css=".totalRow button")
	WebElement checkoutButton;
	
	public CartPage(WebDriver driver) {
		//invoke parent's constructor
//		super(driver);
		this.driver=driver;
		
		//pass the class's driver object as 'this'; as the driver scope is within the constructor, findby need to know what is the driver.
		PageFactory.initElements(driver, this);
	}
		
	public Boolean matchProductsDisplayed(String productName) {
		//list is considered from the cartList
		Boolean match = cartList.stream().anyMatch(cart -> cart.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	public CheckoutPage goToCheckout() {
		checkoutButton.click();
		return new CheckoutPage(driver);
	}


}
