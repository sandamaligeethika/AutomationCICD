package selenium.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) {

		String productName = "ZARA COAT 3";

		// WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		// add global level timeout implicit
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");

		driver.findElement(By.id("userEmail")).sendKeys("akashi@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Akashi98");

		driver.findElement(By.id("login")).click();

		// wait till the page loads all cards ; explicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));

		// now capture all product cards in the page
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));

		// iterate through each product and find the needed product to add to cart

		// instead of driver object which search the whole web page, we hve reduced the
		// scope from product object to card level,
		// so from card level we can look for the text

		// rahul used equals instead of contains and b tag instead of h5
		WebElement prod = products.stream()
				.filter(product -> product.findElement(By.cssSelector("h5")).getText().contains(productName))
				.findFirst().orElse(null);

		// scope is reduced from prod object to the needed card/product
		// click the Add cart button of the filtered product
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();

		// check the success toast message is displayed : so need to wait until the
		// toast msg appear
		// explicit wait

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));

		// also need to wait until the loading screen disappears
//		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));

		// as the above way takes some time to load, and cause performance issue;
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));

		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();

		// validate the product that is selected from the dashboard is displayed in the
		// cart as well

		// capture the products added in the cart section
		List<WebElement> cartList = driver.findElements(By.xpath("//*[@class='cartSection']/h3"));

		// since we need only a condition match, not a total web element; instead of
		// filter()
//		cartList.stream().filter(cart -> cart.getText().equalsIgnoreCase(productName));

		// anyMatch() is used; returns a boolean value
		Boolean match = cartList.stream().anyMatch(cart -> cart.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);

		driver.findElement(By.cssSelector(".totalRow button")).click();
				
		/**
		 * My way of doing the auto suggestive drop down and click pcae order based on
		 * the previous lectures
		 */
		 //Select the country from the auto suggestive drop down
						  
		  driver.findElement(By.cssSelector("[placeholder='Select Country']")).sendKeys("Ind");
		  
		  //wait until all suggestions are loaded
		  wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
		  By.cssSelector(".ta-item.list-group-item.ng-star-inserted")));
		  
		  //plural -> get all the elements that satisfy following 
		  //find a generic locator to capture all the suggested options 
		  List<WebElement> countries =driver.findElements(By.cssSelector("[class='ta-item list-group-item ng-star-inserted']"));
		  
		  countries.stream().filter(country ->country.getText().equalsIgnoreCase("India")).findFirst().ifPresent(t -> t.click() );
		  
		  driver.findElement(By.className("action__submit")).click();
						 

		/**
		 * Rahul's way
		 */

		// using Action class

		Actions action = new Actions(driver);
		action.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build()
				.perform();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));

		driver.findElement(By.xpath("//button[contains(@class,'ta-item')][2]")).click();
		driver.findElement(By.className("action__submit")).click();
		
		//thank you page
		String confirmMsg = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));
		
		//close the browser
		//driver.close();
	}

}
