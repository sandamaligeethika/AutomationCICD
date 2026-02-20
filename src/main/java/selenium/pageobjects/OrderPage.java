package selenium.pageobjects;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderPage {

	WebDriver driver;

	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> orderList;
	
	@FindBy(css=".totalRow button")
	WebElement checkoutButton;
	
	public OrderPage(WebDriver driver) {
		//invoke parent's constructor
//		super(driver);
		this.driver=driver;
		
		//pass the class's driver object as 'this'; as the driver scope is within the constructor, findby need to know what is the driver.
		PageFactory.initElements(driver, this);
	}
		
	public Boolean matchOrdersDisplayed(String productName) {
		//list is considered from the cartList
		Boolean match = orderList.stream().anyMatch(order -> order.getText().equalsIgnoreCase(productName));
		return match;
	}

}
