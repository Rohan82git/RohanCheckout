package TestBase;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;

import Base.ControlActionsCalandar;
import Pages.LoginPage;

public class VagaroTestBase {

	protected LoginPage login;
	
	@BeforeClass
	public void setup() {
		System.out.println("PREREQUISITE - Login Vagaro using valid credentials");
		ControlActionsCalandar.start();
		
		LoginPage in = new LoginPage();
		login = in.loginVagaro("usfulldeposit", "Vagaro@09");

		String actualUrl = login.getCurrentUrl();
		String ExpectedUrl = "https://us02.vagaro.com/merchants/calendar";
		if (actualUrl == ExpectedUrl) {
			Assert.assertEquals(actualUrl, ExpectedUrl);
		}
		else {
			LoginPage login = new LoginPage();
			login.Multilocation("US02 General QC");
			login.ApplyButton();
		}

		
		
		
	}
}
