package org.openmrs.demo;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Hybrid_FrameWork_Test extends OpenMrs_TestNG_BaseClass{
	
@Test(dataProvider = "RegisterPatientData")
	
	public void registrationTest(Map<String, String> testData) {
		Assert.assertTrue(homePage.verifyTile("Register a patient"), "Register Tile is Not Displayed");
		homePage.clickRegisterTile("Register a patient");
		Assert.assertTrue(homePage.verifyRegisterPage("Register a patient"), "RegisterPage is Not Displayed");
		registrationPage.setUserName(testData.get("Name"));
		registrationPage.clickNextButton();
		registrationPage.setGender(testData.get("Gender"));
		registrationPage.clickNextButton();
		registrationPage.setDateOfBirth(testData.get("DateofBirth"));
		registrationPage.clickNextButton();
		registrationPage.setAdress(testData.get("Address"));
		registrationPage.clickNextButton();
		registrationPage.setPhoneNo(testData.get("PhoneNumber"));
		registrationPage.clickNextButton();
		registrationPage.clickNextButton();

		Assert.assertTrue(registrationPage.verifyRegisPatitDetails(testData.get("Name"), testData.get("Gender"), testData.get("DateofBirth"), testData.get("PhoneNumber")),
				"Register Patient Details are not Matching");
		registrationPage.clickPatientDetailsConfirm();
		System.out.println("Patient Details are Registered Sucessfully");
		Assert.assertTrue(regispatdetailsPage.verifyPatientName(testData.get("Name")), "Patient Name is Not Matching");
		String PatientID = regispatdetailsPage.getPatientId();
		System.out.println(PatientID);
		commons.setTestPropertyInTestProperties("patient.id", PatientID);

	}
}
