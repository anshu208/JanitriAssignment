package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;



public class BaseClass {

	
	public static WebDriver driver;
	public Properties p;
	
	@BeforeMethod
	public void setup() throws IOException {
		
		//loading config.properties file (we have to use special class "Properties" class.
		FileReader file = new FileReader("./src//test//resources//config.properties");
		//creating object of the properties cass
		p=new Properties();
		//this is loading the file, now we can use properties using p
		p.load(file);
		
		// Configure Chrome to auto-accept notifications
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", 1); // 1 = Allow, 2 = Block, 0 = Ask
        options.setExperimentalOption("prefs", prefs);
        
        
		driver = new ChromeDriver(options);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get(p.getProperty("appUrl"));
		
		
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
}
