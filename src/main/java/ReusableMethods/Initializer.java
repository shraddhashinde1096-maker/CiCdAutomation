package ReusableMethods;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Initializer {

	public WebDriver driver;
	
	@BeforeMethod
	public void initialLaunch() throws IOException {
		
		Properties prop= new Properties();
		FileInputStream file= new FileInputStream(System.getProperty("user.dir")+"//DataFile.properties");
		prop.load(file);
		String browserName= prop.getProperty("browser");
		if (browserName.equalsIgnoreCase("chrome")) {
		
		 WebDriverManager.chromedriver().setup();
			 driver = new ChromeDriver();
			//driver.get("https://rahulshettyacademy.com/client");
			driver.manage().window().maximize();
		}
		else {
			System.out.println("No broswer name");
		}
	}
	
	@AfterMethod
	public void tearDown() {
		driver.close();
	}
	
	
}
