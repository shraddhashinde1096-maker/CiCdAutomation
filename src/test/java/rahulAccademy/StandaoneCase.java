package rahulAccademy;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import DataProvider.JsonReader;
import PageObjectModel.CartPage;
import PageObjectModel.Landingpage;

import PageObjectModel.ProductCart;
import ReusableMethods.Initializer;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StandaoneCase extends Initializer {
	
	@Test (dataProvider="getData")
	
	public void SubmitOrder(HashMap<String,String> hashvariable) throws IOException, InterruptedException {
		//String SelectedProductname = "ZARA COAT 3";

		Landingpage landingpage = new Landingpage(driver);
		landingpage.goTo();
		landingpage.landing(hashvariable.get("email"),hashvariable.get("passwrd")); //sTejasHirlekar@gamil.com
		ProductCart prodcart = new ProductCart(driver);
		List<WebElement> prodlistt= prodcart.getProductList();
		System.out.println(prodlistt.size());
	
	prodcart.addCart(hashvariable.get("Prodname"));
	System.out.println("byee");
	CartPage cartPageVar = new CartPage(driver);
	cartPageVar.checkout();
	cartPageVar.lastMsg();	
	//prodcart.getScreenshot("Testing Screenshot 1");
    prodcart.checkOrders(hashvariable.get("Prodname"), hashvariable.get("snapImange"));
}
	/*
    @DataProvider
    public Object[][] getData() {
	 return new Object[][] {{"shraddhashinde1096@gmail.com","Qwerty@098","ZARA COAT 3"}, {"sTejasHirlekar@gamil.com","Qwerty@987","IPHONE 13 PRO"}};
}  */
	@DataProvider
	public Object[][] getData() throws IOException {
	HashMap <String,String> map= new HashMap<String,String>();
		map.put("email","shraddhashinde1096@gmail.com");
		map.put("passwrd", "Qwerty@098");
		map.put("Prodname", "ZARA COAT 3");
		map.put("snapImange", "OneScreen");
	
		return new Object[][] {{map}};
	}
	
	
	
	
	
	
}
