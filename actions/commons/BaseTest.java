package commons;

import java.time.Duration;
import java.util.Random;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;
import org.testng.Reporter;

public class BaseTest {
	protected final Logger log; 
	
	//constructor
	public BaseTest() {
		log = LogManager.getLogger(getClass());
	}
	
	protected String projectPath = System.getProperty("user.dir");
	
	protected WebDriver driver;

	protected WebDriver getBrowserDriver(String browserName) {
		BrowserList browser = BrowserList.valueOf(browserName.toUpperCase());
		/*
		 * if (browser == BrowserList.FIREFOX) {
		 * //System.setProperty("webdriver.gecko.driver", projectPath +
		 * "/browserDrivers/geckodriver"); //webdrivermanger ver. 4/5
		 * //WebDriverManager.firefoxdriver().setup(); //driver = new FirefoxDriver();
		 * 
		 * //webdrivermanager ver. 5 //driver =
		 * WebDriverManager.firefoxdriver().create();
		 * 
		 * //Use selenium manager, selenium ver 4+ driver = new FirefoxDriver(); } else
		 * if (browser == BrowserList.CHROME) { driver = new ChromeDriver(); } else if
		 * (browser == BrowserList.EDGE) { driver = new EdgeDriver(); } else if (browser
		 * == BrowserList.OPERA) { //driver = WebDriverManager.operadriver().create(); }
		 * else if (browser == BrowserList.SAFARI) { driver = new SafariDriver(); } else
		 * { throw new RuntimeException("Browser name is invalid"); }
		 */

		switch (browser) {
		case FIREFOX:
			driver = new FirefoxDriver();
			break;
		case CHROME:
			driver = new ChromeDriver();
			break;
		case EDGE:
			driver = new EdgeDriver();
			break;
		case SAFARI:
			driver = new SafariDriver();
			break;
		default:
			throw new RuntimeException("Browser name is invalid");
		}

		// driver.manage().window().maximize();
		driver.manage().window().setPosition(new Point(0, 0));
		//driver.manage().window().setSize(new Dimension(1920, 1080));
		driver.manage().window().setSize(new Dimension(1680 , 1050));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(GlobalConstants.LONG_TIMEOUT));
		driver.get("https://demo.nopcommerce.com/");
		return driver;
	}
	
	protected WebDriver getBrowserDriver(String browserName, String url) {
		BrowserList browser = BrowserList.valueOf(browserName.toUpperCase());

		switch (browser) {
		case FIREFOX:
			driver = new FirefoxDriver();
			break;
		case CHROME:
			driver = new ChromeDriver();
			break;
		case EDGE:
			driver = new EdgeDriver();
			break;
		case SAFARI:
			driver = new SafariDriver();
			break;
		default:
			throw new RuntimeException("Browser name is invalid");
		}

		// driver.manage().window().maximize();
		driver.manage().window().setPosition(new Point(0, 0));
		//driver.manage().window().setSize(new Dimension(1920, 1080));
		driver.manage().window().setSize(new Dimension(1680 , 1050));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(GlobalConstants.LONG_TIMEOUT));
		driver.get(url);
		return driver;
	}

	protected String getEmailRandom() {
		Random rand = new Random();
		return "FelixNguyen" + rand.nextInt(9999) + "@hotmail.com";
	}

	protected void closeBrowser() {
		if (!(driver == null)) {
			driver.quit();
		}
	}

	protected boolean verifyTrue(boolean condition) {
		boolean status = true;
		try {
			Assert.assertTrue(condition);
			log.info("--------------------PASSED--------------------");
		} catch (Throwable e) {
			status = false;
			log.info("--------------------FAILED--------------------");
			VerificationFailures.getFailures().addFailureForTest(Reporter.getCurrentTestResult(), e);
			Reporter.getCurrentTestResult().setThrowable(e);
		}
		return status;
	}

	protected boolean verifyFalse(boolean condition) {
		boolean status = true;
		try {
			Assert.assertFalse(condition);
			log.info("--------------------PASSED--------------------");
		} catch (Throwable e) {
			status = false;
			log.info("--------------------FAILED--------------------");
			VerificationFailures.getFailures().addFailureForTest(Reporter.getCurrentTestResult(), e);
			Reporter.getCurrentTestResult().setThrowable(e);
		}
		return status;
	}

	protected boolean verifyEquals(Object actual, Object expected) {
		boolean status = true;
		try {
			Assert.assertEquals(actual, expected);
			log.info("--------------------PASSED--------------------");
		} catch (Throwable e) {
			status = false;
			log.info("--------------------FAILED--------------------");
			VerificationFailures.getFailures().addFailureForTest(Reporter.getCurrentTestResult(), e);
			Reporter.getCurrentTestResult().setThrowable(e);
		}
		return status;
	}

}
