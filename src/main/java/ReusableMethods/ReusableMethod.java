package ReusableMethods;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReusableMethod {
	WebDriver driver;
	
	public ReusableMethod(WebDriver driver) {
		this.driver= driver; 
		PageFactory.initElements(driver, this);
	}
	@FindBy (css=".fa-shopping-cart")
	WebElement cartIcon ;
	
	@FindBy (css="[routerlink*='myorders']")
	WebElement OrdersButn;
	
	public void waitMethod(By webElementCode) {
		WebDriverWait wait= new WebDriverWait (driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(webElementCode));
		}
	
	public void waitMethodInvisible(WebElement toster) {
		WebDriverWait wait= new WebDriverWait (driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(toster));
		}
	
	public void cart () {
		cartIcon.click();
	}
	public void ordersSection() {
		OrdersButn.click();
	}
	
	public void getScreenshot(String snapName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File sourcefile = ts.getScreenshotAs(OutputType.FILE);
		File destinationFile= new File("C://Users//shraddha//eclipse-workspace//SeleniumDemo//test-output//Screenshots//"+snapName+".png");
		FileUtils.copyFile(sourcefile, destinationFile);
	}
}
