package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import ReusableMethods.ReusableMethod;

public class CartPage extends ReusableMethod {

	WebDriver driverC;
	public CartPage(WebDriver driver) {
		super(driver);
		this.driverC=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (css=".totalRow button")
		WebElement checkOut;
   @FindBy (css = "[placeholder='Select Country']")
   WebElement country;
   
   By dropdwn = By.cssSelector(".ta-results");
   By load = By.cssSelector(".hero-primary");
  
   @FindBy (css = "button.ta-item:nth-child(3)")
	WebElement submitOne;
   @FindBy (css =".action__submit")
   WebElement submitTwo;
   @FindBy (css=".hero-primary")
   WebElement textmsg;
	
	public void checkout() throws InterruptedException {
		checkOut.click();
		Actions a = new Actions(driverC);
		a.sendKeys(country,"india").build().perform();
		waitMethod(dropdwn);
		submitOne.click();
		//waitMethod(load);
		Thread.sleep(3000);

	}
	
	public void lastMsg() throws InterruptedException {
		submitTwo.click();
		Thread.sleep(3000);

		String message= textmsg.getText();
		Assert.assertEquals(message, "THANKYOU FOR THE ORDER.");
		System.out.println("Byyeee byeee");
	}
	
}
