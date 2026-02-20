package selenium.tests;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;
import selenium.TestComponents.BaseTest;
import selenium.pageobjects.CartPage;
import selenium.pageobjects.CheckoutPage;
import selenium.pageobjects.ConfirmationPage;
import selenium.pageobjects.OrderPage;
import selenium.pageobjects.ProductCatalogue;

//import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * This another Test Case to go on Happy Path
 */

public class SubmitOrder extends BaseTest {

	// common to the class
	String productName = "ZARA COAT 3";
	String email = "akashi@gmail.com";
	String password = "Akashi98";
	String country = "india";

	// removed the main method and replaced with @Test method
	@Test
	public void submitOrder() throws IOException, InterruptedException {

		// used one method to initialize the driver + call the application

		// this will be called in BeforeMethod in lec 167
		// LoginPage loginPage = launchApplication();

		// pass the email and password
		ProductCatalogue productCatalog = loginPage.loginApplication(email, password);

		productCatalog.getProductList();

		// get the needed product and add to cart
		productCatalog.addProductToCart(productName);

		// even goTOCart is not implemented in productCatalogue class, since it inherits
		// abstract component class
		// using child object can call the methods of parent
		CartPage cartpage = productCatalog.goToCart();

		// capture the products added in the cart section, match the product name
		Boolean match = cartpage.matchProductsDisplayed(productName);
		Assert.assertTrue(match);

		CheckoutPage checkOut = cartpage.goToCheckout();

		// select a country from the drop down
		checkOut.selectCountryAndPlaceOrder(country);

		// place the order
		ConfirmationPage confirm = checkOut.goToConfirmation();

		// thank you page
		String confirmMsg = confirm.getThankYou();
		Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));

		// close the browser using @After method
		// driver.close();
	}

	// To verify "ZARA COAT 3" is displaying in Orders Tab
	// run this test, after above test
	@Test(dependsOnMethods = { "submitOrder" })
	public void OrderVerificationTest() {

		// login to the application
		ProductCatalogue productCatalog = loginPage.loginApplication(email, password);
		OrderPage order = productCatalog.goToOrder();

		// capture the products added in the cart section, match the product name
		Boolean match = order.matchOrdersDisplayed(productName);
		Assert.assertTrue(match);

	}

}
