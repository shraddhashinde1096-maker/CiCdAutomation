package PageObjectModel;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ReusableMethods.ReusableMethod;

public class ProductCart extends ReusableMethod {
      WebDriver driverP;
	
	public ProductCart(WebDriver driver) {
		super(driver);
		this.driverP=driver;
		PageFactory.initElements(driver, this);  
		
	}
	
	@FindBy (css= ".mb-3")  // This will be equal to ---> driverL.findElement(By.id("userEmail"))
	List <WebElement> prodcts;
	@FindBy (css= ".ng-animating")  // This will be equal to ---> driverL.findElement(By.id("userEmail"))
	WebElement tosterMsg;
	
	By productList = By.cssSelector(".mb-3");
	By desireProduct = By.cssSelector(".fa-shopping-cart");
	By visibilityMsg = By.cssSelector("#toast-container");
	By cartWait = By.cssSelector(".cartSection");

	public List<WebElement> getProductList() {
		// before product list we need to wait sometime hence call waitMethod()
		waitMethod(productList);
		// retrieve all the products inside this method.
		return prodcts;
	}
	
	public WebElement getDesiredProduct(String productNaame){
		
		WebElement desiredProduct = getProductList().stream().filter(s -> 
		s.findElement(By.xpath("//h5/b")).getText().equalsIgnoreCase(productNaame)).findFirst().orElse(null);
		// Once we got the product we will find web-element for Add to cart on PRODUCT LEVEL as below
		return desiredProduct;
	}
	 public void addCart(String prodnaam) throws IOException {
		 WebElement prr = getDesiredProduct(prodnaam);
		 prr.findElement(desireProduct).click();
		 waitMethod(visibilityMsg);
		 waitMethodInvisible(tosterMsg);
		 cart();
		 waitMethod(cartWait);
	 }
		
	public void checkOrders(String odernameForProduct,String snap) throws IOException {
		VerifyOrders ordr= new VerifyOrders(driverP);
		ordr.goToOrder(odernameForProduct);
		getScreenshot(snap);
	}
	
}












