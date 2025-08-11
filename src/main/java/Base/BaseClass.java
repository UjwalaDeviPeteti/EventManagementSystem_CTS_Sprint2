package Base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

//import java.util.logging.LogManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


import io.github.bonigarcia.wdm.WebDriverManager;


public class BaseClass {
//
//		 static WebDriver driver;
//	     static Properties p;
//	     static Logger logger;
//	  	     
//	public static WebDriver initilizeBrowser() throws IOException
//	{
//		if(getProperties().getProperty("execution_env").equalsIgnoreCase("remote"))
//		{
//			DesiredCapabilities capabilities = new DesiredCapabilities();
//			
//			//os
//			if (getProperties().getProperty("os").equalsIgnoreCase("windows")) {
//			    capabilities.setPlatform(Platform.WIN11);
//			} else if (getProperties().getProperty("os").equalsIgnoreCase("mac")) {
//			    capabilities.setPlatform(Platform.MAC);
//			} else {
//			    System.out.println("No matching OS..");
//			      }
//			//browser
//			switch (getProperties().getProperty("browser").toLowerCase()) {
//			    case "chrome":
//			        capabilities.setBrowserName("chrome");
//			        break;
//			    case "edge":
//			        capabilities.setBrowserName("MicrosoftEdge");
//			        break;
//			    default:
//			        System.out.println("No matching browser");
//			     }
//	       
//	        driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),capabilities);
//			
//		}
//		else if(getProperties().getProperty("execution_env").equalsIgnoreCase("local"))
//			{
//				switch(getProperties().getProperty("browser").toLowerCase()) 
//				{
//				case "chrome":
//			        driver=new ChromeDriver();
//			        break;
//			    case "edge":
//			    	driver=new EdgeDriver();
//			        break;
//			    default:
//			        System.out.println("No matching browser");
//			        driver=null;
//				}
//			}
//		 driver.manage().deleteAllCookies(); 
//		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		 driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
//		 
//		 return driver;
//		 
//	}
//	
//	public static WebDriver getDriver() {
//			return driver;
//		}
//
//	public static Properties getProperties() throws IOException
//	{		 
//		FileReader file=new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\Configuration\\config.properties");
//        p=new Properties();
//		p.load(file);
//		return p;
//	}
//	
//	public static Logger getLogger() 
//	{		 
//		logger=LogManager.getLogger(); //Log4j
//		return logger;
//	}
	
	
	public static WebDriver driver;
    protected static Properties config = new Properties();
    private static final Logger logger = LogManager.getLogger(BaseClass.class);

    // Load config.properties
    public static void loadConfig() {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/Configuration/config.properties");
            config.load(fis);
            logger.info("Read Property file");
        } catch (IOException e) {
            System.out.println("Failed to load configuration: " + e.getMessage());
        }
    }

    // Initialize browser based on config
    public static void initializeBrowser() {
        loadConfig();
        String browser = config.getProperty("browser", "chrome");
        logger.info("Launching browser...");
        int implicitWait = Integer.parseInt(config.getProperty("implicitWait", "10"));

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            logger.info("Launching Chrome browser...");
        }
        
        else if(browser.equalsIgnoreCase("firefox")){
        	 WebDriverManager.firefoxdriver().setup();
             driver = new FirefoxDriver();
             logger.info("Launching Firefox browser...");
        }
        	
        
        // You can add other browsers like Firefox, Edge etc.

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        logger.info("Maximixing the browser");
    }

    // Open application using config URL
    public static void openApplication() {
        String url = config.getProperty("url");
        driver.get(url);
        logger.info("Naivagated to url");
    }

    // Close the browser
    public static void closeBrowser() {
        if (driver != null) {
            driver.quit();
            logger.info("Closed Browser");  
        }
    }
    
    public static WebDriver getDriver() {
        return driver;
    }
}