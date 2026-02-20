package selenium.abstract_components;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import selenium.pageobjects.CartPage;
import selenium.pageobjects.OrderPage;

public class AbstractComponent {

	WebDriver driver;

	public AbstractComponent(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="[routerlink*='cart']")
	WebElement cartIconInHeader;
	
	@FindBy(css="[routerlink*='myorders']")
	WebElement orderIconInHeader;

	public void waitForElementToAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	public void waitForWebElementToAppear(WebElement webElement) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(webElement));
	}

	public void waitForElementToDisapper(WebElement webElement) throws InterruptedException {

		// here it takes more time as it takes some time to disappear some behind the
		// scenes spinners as well; so rahul removed these 2 lines and add thread.sleep

		/**
		 * There are some two lax users at a time concurrently
		 * 
		 * using this application as per traffic what we have
		 * 
		 * from Google Analytics.
		 * 
		 * And our applications are not heavy servers, right?
		 * 
		 * We are not a real-time e-commerce site
		 * 
		 * to handle so much upload.
		 * 
		 * So that's why to maintain cost balance and everything,
		 * 
		 * we are doing some workaround which made you
		 * 
		 * to wait four seconds of that.
		 * 
		 * So if you really don't want to wait that much seconds,
		 * 
		 * I would just recommend for temporary time being,
		 * 
		 * you can add like this thread.sleep.
		 */

		/*
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		 * wait.until(ExpectedConditions.invisibilityOf(webElement));
		 */

		Thread.sleep(1000);
	}
	
	//sth that can be used by all pages are included in the Abstract class
	public CartPage goToCart() {
		cartIconInHeader.click();
		
		//to reduce the creation of new objects, used this way
		return new CartPage(driver);
	}

	
	//sth that can be used by all pages are included in the Abstract class
	public OrderPage goToOrder() {
		orderIconInHeader.click();
		
		//to reduce the creation of new objects, used this way
		return new OrderPage(driver);
	}
}
