package selenium.TestComponents;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import selenium.pageobjects.LoginPage;

public class BaseTest {

	//commonly used variables by child classes as well
	public WebDriver driver;
	public LoginPage loginPage;

	public WebDriver initializeDriver() throws IOException {

		// properties: java.util
		Properties property = new Properties();

		// converted the file to an input stream + path as getProperty because for some other user this path will give an error
		//so not hard coding the project path
		FileInputStream file = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\main\\java\\selenium\\resources\\GlobalData.property");

		// need a input stream argument
		property.load(file);

		// calling the global properties defined in the property file
		String browserName = property.getProperty("browser");

		// invoking the browser
		if (browserName.equalsIgnoreCase("chrome")) {
			// WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();

		} else if (browserName.equalsIgnoreCase("firefox")) {

		}

		// add global level timeout implicit
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.manage().window().maximize();

		
		//return the initialized driver
		return driver;

	}
	
	@BeforeMethod(alwaysRun = true)
	//launch the application which is common
	public LoginPage launchApplication() throws IOException {
		driver = initializeDriver();
		
		//page object modal
		loginPage = new LoginPage(driver);
		
		//navigate to login url
		loginPage.goTo();
		return loginPage;
	}
	
	@AfterMethod(alwaysRun = true)
	public void closeAll() {
		driver.close();
	}
}
