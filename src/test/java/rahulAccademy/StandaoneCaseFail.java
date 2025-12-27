package rahulAccademy;

import org.testng.annotations.Test;

import PageObjectModel.Landingpage;
import ReusableMethods.Initializer;

public class StandaoneCaseFail extends Initializer{

	
	@Test
	public void failToLogin() throws InterruptedException {
		
		Landingpage landingpage = new Landingpage(driver);
		landingpage.goTo();
		
	}
	
	
}
