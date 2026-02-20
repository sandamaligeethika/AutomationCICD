package selenium.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import selenium.abstract_components.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {

	WebDriver driver;

	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver = driver;

		// pass the class's driver object as 'this'; as the driver scope is within the
		// constructor, findby need to know what is the driver.
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".mb-3")
	List<WebElement> products;

	@FindBy(css = ".ng-animating")
	WebElement screenLoadingIcon;

	// just a locator; no connection with the page factory since this is not
	// starting with driver.find.....
	By productLocator = By.cssSelector(".mb-3");
	By selectedProductAdd = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");

	public List<WebElement> getProductList() {
		// wait till the products load
		waitForElementToAppear(productLocator);

		// after the products are load, calling the FindBy and collecting to a list and
		// return
		return products;
	}

	public WebElement getProductByName(String productName) {
		WebElement prod = this.products.stream()
				.filter(product -> product.findElement(By.cssSelector("h5")).getText().contains(productName))
				.findFirst().orElse(null);

		return prod;
		// rahul used getProductList() instead of this.products
	}

	public void addProductToCart(String productName) throws InterruptedException {
		WebElement prod = getProductByName(productName);
		prod.findElement(selectedProductAdd).click();

		waitForElementToAppear(toastMessage);

		waitForElementToDisapper(screenLoadingIcon);
	}

}
