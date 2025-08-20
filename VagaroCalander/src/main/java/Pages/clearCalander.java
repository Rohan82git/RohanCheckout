package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Base.ControlActionsCalandar;

public class clearCalander extends ControlActionsCalandar {

	private String CountAppointments = "(//div[@class='CustName  CustNameBold'])";
	private String Appointments = "(//div[@class='CustName  CustNameBold'])[%d]";
	private String AppoitmentStatus = "//div[@id='statusmenucontent']";
	private String UndoCheckout = "//li[contains(@class,'diplay undocheckout')]";
	private String Undocheckoutpopup = "//div//button[text()='Yes']";
	private String deleteSingleApppopup = "//div[@class='gencutom-title modal-title']/..";
	private String deleteSingleApp = "//div[@class='sa-confirm-button-container']//button";
	private String Delete = "//div[@id='AppDelete']";
	private String deletepopup = "//div//span[text()='Delete  Appointment']";
	private String deletemultipleappointment = "//input[@id='rdoTodayAppt']/..";
	private String deleteMultiAppPopupButton = "//input[@id='btnSubmitEditRecCal']";
	private String All_Service = "//input[@id='chkCheckALLAppt']/..";
	private String delete_All_App = "//input[@id='btnOk']";
	private String Dont_refund = "//input[@id='btnCancel' and @class = 'button-type-flatGray']";
	private String delete_after_Refund = "//input[@id='btnOK' and @value = 'Delete']";

	public void waittoloadPage() {
		waitForPageToLoad(driver);
	}

	public int CountOfAppoiments() {
		waittoloadPage();
		List<WebElement> appointments = driver.findElements(By.xpath(CountAppointments));
		int count = appointments.size();
		// System.out.println("Count of appointment is " + count);
		return count;
	}

	public void SelectAndDeleteAppointment() throws Exception {
		waitForPageToLoad(driver);
		for (int i = 1; i <= CountOfAppoiments(); i++) {
			String Appointment = String.format(Appointments, 1);
			Click("XPATH", Appointment, false);
			String Text = getText("XPATH", AppoitmentStatus, false);
			String Expected = "Appointment is completed";
			if (Text.contains(Expected)) {
				undocheckout();
				waitForPageToLoad(driver);
				Click("XPATH", Appointment, false);
				Click("XPATH", Delete, false);
				try {
					Click("XPATH", Dont_refund, false);
					Click("XPATH", delete_after_Refund, false);
				} catch (Exception e) {
					System.out.println("Not paid appointment");
				}
			} else {
				Click("XPATH", Delete, false);

				try {
					singleAppointmentDeletepopup();
				} catch (Exception e) {
					hadleDeleteAppointmentpopup();
				}
			}
		}
	}

	public void undocheckout() {
		Click("XPATH", UndoCheckout, false);
		Click("XPATH", Undocheckoutpopup, false);
	}

	public void hadleDeleteAppointmentpopup() throws Exception {

		Click("XPATH", deletemultipleappointment, false);
		Click("XPATH", deleteMultiAppPopupButton, false);
		Click("XPATH", All_Service, false);
		Click("XPATH", delete_All_App, false);
		try {
			Click("XPATH", Dont_refund, false);
			Click("XPATH", delete_after_Refund, false);
		} catch (Exception e) {
			System.out.println("Not paid appointment");
		}

	}

	public void singleAppointmentDeletepopup() throws Exception {

		Click("XPATH", deleteSingleApp, false);
		try {
			Click("XPATH", Dont_refund, false);
			Click("XPATH", delete_after_Refund, false);
		} catch (Exception e) {
			System.out.println("Not paid appointment");
		}
	}
}
