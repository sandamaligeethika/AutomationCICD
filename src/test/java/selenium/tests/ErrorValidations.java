package selenium.tests;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;
import selenium.TestComponents.BaseTest;

//import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * This another Test Case to check errors
 */

public class ErrorValidations extends BaseTest {

	// removed the main method and replaced with @Test method
	@Test(groups= {"ErrorHandling"})
	public void submitOrder() throws IOException, InterruptedException {

		// String productName = "ZARA COAT 3";
		String email = "akashi@g.com";
		String password = "Akash";
		// String country = "india";

		// pass incorrect email and password
		loginPage.loginApplication(email, password);

		loginPage.getErrorMessage();
		Assert.assertEquals("Incorrect email or password.", loginPage.getErrorMessage());

	}

}
