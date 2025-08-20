package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import Base.ControlActionsCalandar;
import net.datafaker.Faker;

public class CheckoutWithCC extends ControlActionsCalandar {
	
	@FindBy(xpath = "//div//h4[text()='Customer Information']")
	WebElement CustomerInformationPopup ;
	
	@FindBy(xpath = "//input[@id='txtEmail']")
	WebElement emailId ;
	
	@FindBy(xpath = "//button[@id='btnCustomerSave']")
	WebElement save ;
	
	@FindBy(xpath = "//input[@name='txtFirstNameCust']")
	WebElement FirstName;
	
	@FindBy(xpath = "//input[@name='txtLastNameCust']")
	WebElement LastName;
	
	@FindBy(xpath = "//button[@class='btn common-btn-style common-green-btn marginleft15']")
	WebElement AddCustomer;
	
	public CheckoutWithCC() {
		PageFactory.initElements(driver, this);
	}
	

	public void EnterCustomerdetails() {
		Faker faker = new Faker();
		String firstName = faker.name().firstName();
		System.out.println("First Name: " + firstName);
		String lastName = faker.name().lastName();
        System.out.println("Last Name: " + lastName);
        int num = faker.number().numberBetween(10000, 99999);
        System.out.println("5-digit number: " + num);
        String mailId = firstName+lastName+num+"@sharklasers.com";
        System.out.println("EmailId: " + mailId);
        //wait.until(ExpectedConditions.visibilityOf(FirstName));
        FirstName.sendKeys(firstName);
        //wait.until(ExpectedConditions.visibilityOf(LastName));
        LastName.sendKeys(lastName);
       // wait.until(ExpectedConditions.visibilityOf(emailId));
        emailId.sendKeys(mailId);
       // wait.until(ExpectedConditions.visibilityOf(save));
        save.click();
	} 
	public boolean customerInforationPopup() {
		return CustomerInformationPopup.isDisplayed();
	}
	public void AddCustomer() {
		AddCustomer.click();
	}
	
}
