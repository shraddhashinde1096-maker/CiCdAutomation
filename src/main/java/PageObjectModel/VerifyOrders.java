package PageObjectModel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import ReusableMethods.ReusableMethod;

public class VerifyOrders extends ReusableMethod {
    WebDriver driverC;
	public VerifyOrders(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driverC=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy (xpath="//tr[@class='ng-star-inserted']/td[2]")
	List<WebElement> products;
	By table= By.cssSelector(".table-bordered");
	
	public void goToOrder(String OrderProductName) {
		ordersSection();
		waitMethod(table);
		for(WebElement e:products ) {
			 OrderProductName=e.getText();
		}
			if(OrderProductName.equalsIgnoreCase("ZARA COAT 3")) {
				System.out.println ("Zara product is selected");
			}
			else {System.out.println("Zara is not there");}
		}
		
	}

	

