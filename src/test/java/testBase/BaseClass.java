package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.AbstractDriverOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	public static WebDriver driver; // common variable
	public Logger logger;
	public Properties p;

	@BeforeClass(groups = { "Sanity", "Regression", "Master" })
	@Parameters({ "os", "browser" })
	public void setup(String os, String browser) throws IOException {

		// loading config.properties file
		FileReader file = new FileReader(".//src//test//resources//config.properties");
		p = new Properties();
		p.load(file);
		// takes automatically take log4j2 xml file
		logger = LogManager.getLogger(this.getClass());

//		if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {
//			DesiredCapabilities capabilities = new DesiredCapabilities();
//
//			if (os.equalsIgnoreCase("windows")) {
//				capabilities.setPlatform(Platform.WIN11);
//			} else if (os.equalsIgnoreCase("mac")) {
//				capabilities.setPlatform(Platform.MAC);
//			} else {
//				System.out.println("No matching os");
//			}
//
//			if (browser.equalsIgnoreCase("chrome")) {
//				capabilities.setBrowserName("chrome");
//			} else if (browser.equalsIgnoreCase("edge")) {
//				capabilities.setBrowserName("MicrosoftEdge");
//			} else {
//				System.out.println("No matching browser");
//			}
//
//			driver = new RemoteWebDriver(new URL("http://192.168.1.4:4444"), capabilities);
		
		if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {
		    AbstractDriverOptions<?> options;

		    // 1. Initialize the correct modern options object
		    if (browser.equalsIgnoreCase("chrome")) {
		        ChromeOptions chromeOptions = new ChromeOptions();
		        chromeOptions.addArguments("--no-sandbox");
		        chromeOptions.addArguments("--disable-dev-shm-usage");
		        chromeOptions.addArguments("--remote-allow-origins=*");
		        options = chromeOptions;
		    } else if (browser.equalsIgnoreCase("edge")) {
		        EdgeOptions edgeOptions = new EdgeOptions();
		        edgeOptions.addArguments("--no-sandbox");
		        edgeOptions.addArguments("--disable-dev-shm-usage");
		        edgeOptions.addArguments("--remote-allow-origins=*");
		        options = edgeOptions;
		    } else {
		        System.out.println("No matching browser configuration found");
		        return; 
		    }

		    // 2. Set the platform safely (Docker containers are Linux, not Windows/Mac)
		    if (os.equalsIgnoreCase("windows")) {
		        options.setPlatformName("WINDOWS");
		    } else if (os.equalsIgnoreCase("mac")) {
		        options.setPlatformName("MAC");
		    } else if (os.equalsIgnoreCase("linux")) {
		        options.setPlatformName("LINUX");
		    } else {
		        // Fallback: If your Docker node is Linux, don't break the session by forcing a desktop OS
		        System.out.println("Unknown OS targeting local container platform environment.");
		    }

		    // 3. Instantiate the RemoteWebDriver safely using Options instead of Capabilities
		    driver = new RemoteWebDriver(new URL("http://192.168.1.4:4444"), options);
		}


		if (p.getProperty("execution_env").equalsIgnoreCase("local")) {
			switch (browser) {
			case "chrome":
				driver = new ChromeDriver();
				break;
			case "edge":
				driver = new EdgeDriver();
				break;
			case "firefox":
				driver = new FirefoxDriver();
				break;
			default:
				System.out.println("Invalid Browser Type");
				return;
			}
		}
		// driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.get("https://tutorialsninja.com/demo/");
		driver.get(p.getProperty("appURL"));
		driver.manage().window().maximize();
	}

	@AfterClass(groups = { "Sanity", "Regression", "Master" })
	public void tearDown() {
		driver.quit();
	}

	public String randomString() {
		// from commons lib
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}

	public String randomNumbers() {
		String generatedNumber = RandomStringUtils.randomNumeric(10);
		return generatedNumber;
	}

	public String randomAlphanumeric() {
		String generatedString = RandomStringUtils.randomAlphabetic(4);
		String generatedNumber = RandomStringUtils.randomNumeric(4);
		return (generatedString + "@" + generatedNumber);
	}

	public String captureScreen(String tname) {
		String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

		TakesScreenshot screenshot = (TakesScreenshot) driver;
		File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);

		String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile = new File(targetFilePath);

		sourceFile.renameTo(targetFile);

		return targetFilePath;

	}
}
