package testScipt;

import org.testng.Assert;
import org.testng.annotations.Test;

import TestBase.VagaroTestBase;
import Pages.CheckoutWithCC;

public class checkoutWithCC extends  VagaroTestBase{
	
	CheckoutWithCC checkoutWithCC ;

	@Test	
	public void CheckoutWithCovidClean() {
		
		System.out.println("VERIFY - calander page loaded");
		boolean createQuestionBtnFlag = login.iscalanderDisplayed();
		Assert.assertTrue(createQuestionBtnFlag, "Calanderpage was not displayed");
		
		System.out.println("Step1: Go to checkout");
		checkoutWithCC = login.ClickOnCheckout();
		
		System.out.println("Step2: Click on Add new Customer ");
		checkoutWithCC.AddCustomer();
		
		System.out.println("Step3: Verify that Cutomer information popup is open");
		boolean flag = checkoutWithCC.customerInforationPopup();
		Assert.assertTrue(flag, "Popup not Open");
		
		System.out.println("Step5 : Enter firstName ,LastName ,EmailId and Save");
		checkoutWithCC.EnterCustomerdetails();
		
//		System.out.println("Step9 : Click on service");
//		System.out.println("Step10 : Select service , SP and Time");
//		System.out.println("Step11 : Click on Add service");
//		System.out.println("Step12 : Click on CC");
//		System.out.println("Step13 : Click on Checkout");
//		System.out.println("Step14 : Click on Contactless Checkout");
//		System.out.println("Step15 : Verify successfull checkout massage");		
		
	}
}
