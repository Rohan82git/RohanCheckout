package Pages;


import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.ControlActionsCalandar;

public class LoginPage extends ControlActionsCalandar {
	
	@FindBy(xpath = "//a[contains(@class,'list-your-business') and text()='Login']")
	WebElement loginLink;
	
	@FindBy(xpath = "//input[@id='txtUsernameP']")
	WebElement UserName;
	
	@FindBy(xpath = "//input[@id='txtPasswordP']")
	WebElement Password;
	
	@FindBy(xpath = "//input[@name='ctl00$btLogin']")
	WebElement LoginButton;
	
	@FindBy(xpath = "//input[@name='ctl00$VagaroContentPlaceHolder$cboBusinessShopOwner']")
	WebElement ClickOnChooseBusiness;
	
	@FindBy(xpath = "//div//li[@class='rcbHovered multilocation-business-item']")
	WebElement SelectBusiness;
	
	
	@FindBy(xpath = "//input[@type='submit' and @value='Apply']")
	WebElement ClickApply;
	
	private String Day = "//div[@class='scheduler-toolbar']//ul//li//span[text()='Day']";
	private String checkoutpage = "//ul[@id='ulMainElement']/li[3]/a";
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void ClickOnLoginLink() {
		Click(loginLink);
	}
	
	public void enterUserName(String username) {
		EnterText( UserName, username, true);
	}
	public void enterPassword(String password) {
		EnterText(Password, password, true);
	}
	public void ClickOnLogin() {
		Click(LoginButton);
	}
	
	public void Multilocation(String businessname) {
		waitForPageToLoad(driver);	
		EnterText(ClickOnChooseBusiness, businessname, false);
		//String Business = String.format(SelectBusiness,businessname);
		//isElementDisplyed(SelectBusiness,true);
		Click(SelectBusiness);
	}
	
//	public void SelectBusiness(String businessname) {
//		String Business = String.format(SelectBusiness,businessname);
//		isElementDisplyed("XPATH",Business,false);
//		Click("XPATH",Business,false);
//	}
	
	public void ApplyButton() {
		Click(ClickApply);
	}
	
	public String getcurrenturl() {
		return super.getCurrentUrl();
	}
	
	public boolean iscalanderDisplayed() {
		boolean flag = false;
		String currentUrl = driver.getCurrentUrl();
	//	String ExpectedURL = "https://us02.vagaro.com/merchants/calendar";
		if(currentUrl.contains("/merchants/calendar")) {
			flag = true;
		}
		return flag;
	}
	
	public clearCalander ClickOnDayView() {
		waitForPageToLoad(driver);
		Click("XPATH", Day, false);
		return new clearCalander();
	}
	
	public CheckoutWithCC ClickOnCheckout() {
		waitForPageToLoad(driver);
		Click("XPATH", checkoutpage, false);
		return new CheckoutWithCC();
	}
	
	public LoginPage loginVagaro(String username , String password) {
		ClickOnLoginLink();
		enterUserName(username);
		enterPassword(password);
		ClickOnLogin();
		return new LoginPage();
	}

}
