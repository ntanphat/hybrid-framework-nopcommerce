package commons;

import java.time.Duration;
import java.util.Random;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BaseTest {
	protected String projectPath = System.getProperty("user.dir");
	protected WebDriver driver;
	
	protected WebDriver getBrowserDriver(String browserName) {
		BrowserList browser = BrowserList.valueOf(browserName.toUpperCase());
		if (browser == BrowserList.FIREFOX) {
			//System.setProperty("webdriver.gecko.driver", projectPath + "/browserDrivers/geckodriver");
			//webdrivermanger ver. 4/5
			//WebDriverManager.firefoxdriver().setup();
			//driver = new FirefoxDriver();
			
			//webdrivermanager ver. 5
			//driver = WebDriverManager.firefoxdriver().create();
			
			//Use selenium manager, selenium ver 4+
			driver = new FirefoxDriver();
		} else if (browser == BrowserList.CHROME) {
			driver = new ChromeDriver();
		} else if (browser == BrowserList.EDGE) {
			driver = new EdgeDriver();
		} else if (browser == BrowserList.OPERA) {
			//driver = WebDriverManager.operadriver().create();
		} else if (browser == BrowserList.SAFARI) {
			driver = new SafariDriver();
		} else {
			throw new RuntimeException("Browser name is invalid");
		}

		/*
		switch (browserName) {
		case "firefox":
			System.setProperty("webdriver.gecko.driver", projectPath + "/browserDrivers/geckodriver");
			driver = new FirefoxDriver();
			break;
		case "chrome":
			System.setProperty("webdriver.chrome.driver", projectPath + "/browserDrivers/chromedriver");
			driver = new ChromeDriver();
			break;
		case "edge":
			System.setProperty("webdriver.chrome.driver", projectPath + "/browserDrivers/chromedriver");
			driver = new ChromeDriver();
			break;
		case "opera":
			System.setProperty("webdriver.opera.driver", projectPath + "/browserDrivers/operadriver");
			driver = new OperaDriver();
			break;
		default:
			throw new RuntimeException("Browser name is invalid");
		}
		*/
		
		// driver.manage().window().maximize();
		driver.manage().window().setPosition(new Point(0, 0));
		driver.manage().window().setSize(new Dimension(1920, 1080));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demo.nopcommerce.com/");
		return driver;
	}
	
	protected String getEmailRandom() {
		Random rand = new Random();
		return "FelixNguyen" + rand.nextInt(9999) + "@hotmail.com";
	}
	
	protected void closeBrowser() {
		if(!(driver == null)) {
			driver.quit();
		}
	}
}
