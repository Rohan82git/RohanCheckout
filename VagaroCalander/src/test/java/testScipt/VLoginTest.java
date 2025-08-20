package testScipt;

import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.LoginPage;
import TestBase.VagaroTestBase;


@Test
public class VLoginTest extends VagaroTestBase {

	public void verifyLoginPage() {
		String actualUrl = login.getCurrentUrl();
		String ExpectedUrl = "https://us02.vagaro.com/merchants/calendar";
		Assert.assertEquals(actualUrl, ExpectedUrl);

	}
}
