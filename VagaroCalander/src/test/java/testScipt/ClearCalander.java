package testScipt;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.clearCalander;
import TestBase.VagaroTestBase;

public class ClearCalander extends VagaroTestBase {

	clearCalander clearCalander; 
	
	@Test
	public void clearAllAppointMents() throws Exception  {
		
		System.out.println("VERIFY - calander page loaded");
		boolean createQuestionBtnFlag = login.iscalanderDisplayed();
		Assert.assertTrue(createQuestionBtnFlag, "Calanderpage was not displayed");

		
		System.out.println("Click on day");
		clearCalander = login.ClickOnDayView();
	
		
		System.out.println("Count appointment");
		clearCalander.CountOfAppoiments();

//		System.out.println("Select appointment and clcik on it");
//		clearCalander.SelectAppointments();

		System.out.println("Select and delete appoitment");
		clearCalander.SelectAndDeleteAppointment();
		
//		System.out.println("Verify class and delete it");
		
	}
	

}
