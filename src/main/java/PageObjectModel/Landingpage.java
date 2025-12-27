package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import ReusableMethods.ReusableMethod;

public class Landingpage extends ReusableMethod{

	WebDriver driverL;
	public Landingpage(WebDriver driver) {
		super(driver);
		this.driverL=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (id= "userEmail")  // This will be equal to ---> driverL.findElement(By.id("userEmail"))
	WebElement username;
	
	@FindBy (id= "userPassword")
	WebElement password;
	
	@FindBy (id= "login")
	WebElement loginButton;
	
	
	
	public void landing(String usernam, String passwrd) {
		username.sendKeys(usernam);
		password.sendKeys(passwrd);
		loginButton.click();
	}
	
	public void goTo() {
		driverL.get("https://rahulshettyacademy.com/client");
	}
	
}
