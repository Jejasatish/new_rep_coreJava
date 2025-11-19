package org.openmrs.demo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class OpenMrsTestNG_KeywordDriven extends OpenMrs_TestNG_BaseClass {

	@Test
	public void registration() {
		Assert.assertTrue(homePage.verifyTile("Register a patient"), "Register Tile is Not Displayed");
		homePage.clickRegisterTile("Register a patient");
		Assert.assertTrue(homePage.verifyRegisterPage("Register a patient"), "RegisterPage is Not Displayed");
		registrationPage.setUserName("Satish,Jeja");
		registrationPage.clickNextButton();
		registrationPage.setGender("Male");
		registrationPage.clickNextButton();
		registrationPage.setDateOfBirth("27,July,1992");
		registrationPage.clickNextButton();
		registrationPage.setAddress("8-2-613", "Banjara Hills", "Hyderabad", "Telangana", "India", "50000");
		registrationPage.clickNextButton();
		registrationPage.setPhoneNo("987654321");
		registrationPage.clickNextButton();
		registrationPage.clickNextButton();

		Assert.assertTrue(
				registrationPage.verifyRegisterPatientDetails("Satish", "Male", "July", "Hyderabad", "987654321"),
				"Register Patient Details are not Matching");
		registrationPage.clickPatientDetailsConfirm();
		System.out.println("Patient Details are Registered Sucessfully");
		Assert.assertTrue(regispatdetailsPage.verifyPatientName("Satish"), "Patient Name is Matching");
		String PatientID = regispatdetailsPage.getPatientId();
		System.out.println(PatientID);
		commons.setTestPropertyInTestProperties("patient.id", PatientID);

	}

	@Test
	public void findPatient() {
		Assert.assertTrue(homePage.verifyTile("Find Patient Record"));
		homePage.clickFindPatientTile("Find Patient Record");
		Assert.assertTrue(findpatientpage.verifyFindPatientPage());
		findpatientpage.clickFindPatientSearchFeild();
		findpatientpage.setFindPatientRecord(commons.getTestPropertyFromTestProperties("patient.id"));
		findpatientpage.getFindPatientTableColounValue("Identifier")
				.contains(commons.getTestPropertyFromTestProperties("patient.id"));
		findpatientpage.clickFindPatientFirstRecord();
		String actualPatientID = regispatdetailsPage.getPatientId();
		Assert.assertTrue(actualPatientID.equals(commons.getTestPropertyFromTestProperties("patiuent.id")));
		System.out.println("Find patient Record Sucessfully");

	}

	@Test
	public void ActivateVisitsAndAttachments() {

		Assert.assertTrue(startActiveVisits.verifyStartVisitPage());
		startActiveVisits.clickStartVisitsButton();
		Assert.assertTrue(startActiveVisits.verifyStartAVisitPopUpWindow());
		startActiveVisits.clickConfirmStartAVisits();
		Assert.assertTrue(startActiveVisits.verifyEndVisitPage());
		startActiveVisits.clickAttachementButton();
		Assert.assertTrue(startActiveVisits.verifyDropDownBox());
		startActiveVisits.clickDropDownBox();
		startActiveVisits.getFileFromPopUpWindow("TestUpload.txt");
		startActiveVisits.clickTextArea();
		startActiveVisits.setTextArea("TestUpload.txt");
		startActiveVisits.clickUploadFileButton();
		Assert.assertTrue(startActiveVisits.verifyConfirmUploadFile("TestUpload.txt"));
		System.out.println("Patient File Uploaded Sucessfully");

	}

	@Test
	public void deletePatient() {

		Assert.assertTrue(homePage.verifyTile("Find Patient Record"), "Find Patient Tile is not Found");
		homePage.clickFindPatientTile("Find Patient Record");
		Assert.assertTrue(findpatientpage.verifyFindPatientPage(), "FindPatiuent Page is not Found");
		findpatientpage.clickFindPatientSearchFeild();
		findpatientpage.setFindPatientRecord(commons.getTestPropertyFromTestProperties("patient.id"));
		findpatientpage.getFindPatientTableColounValue("Identifier")
				.contains(commons.getTestPropertyFromTestProperties("patient.id"));
		findpatientpage.clickFindPatientFirstRecord();
		Assert.assertTrue(deletePatientPage.verifyGeneralActionOption(), "General Action Text is Not Displayed");
		deletePatientPage.clickDeletePatientOption();
		Assert.assertTrue(deletePatientPage.verifyReasonField(), "Reason Field Box is Not Displayed");
		deletePatientPage.clickReasonTextAreaBox();
		deletePatientPage.setReasonInTextAreaBox("Others");
		deletePatientPage.clickConfirmToDeletePatinetRecord();
		findpatientpage.clickFindPatientSearchFeild();
		findpatientpage.setFindPatientRecord(commons.getTestPropertyFromTestProperties("patient.id"));
		findpatientpage.getFindPatientTableColounValue("Identifier")
				.contains(commons.getTestPropertyFromTestProperties("patient.id"));
		Assert.assertTrue(deletePatientPage.verifyDeletePatientRecordID());
		System.out.println("Patient Record Deleted Sucessfully");
	}
}
