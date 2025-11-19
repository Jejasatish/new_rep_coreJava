package org.openmrs.demo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class OpenMrs_Data_Driven_Test extends OpenMrs_TestNG_BaseClass {

	@Test(dataProvider = "RegisterPatientData")
	
	public void registration(String name, String gender, String dateOfBirth, String address, String phoNumber) {
		Assert.assertTrue(homePage.verifyTile("Register a patient"), "Register Tile is Not Displayed");
		homePage.clickRegisterTile("Register a patient");
		Assert.assertTrue(homePage.verifyRegisterPage("Register a patient"), "RegisterPage is Not Displayed");
		registrationPage.setUserName(name);
		registrationPage.clickNextButton();
		registrationPage.setGender(gender);
		registrationPage.clickNextButton();
		registrationPage.setDateOfBirth(dateOfBirth);
		registrationPage.clickNextButton();
		registrationPage.setAdress(address);
		registrationPage.clickNextButton();
		registrationPage.setPhoneNo(phoNumber);
		registrationPage.clickNextButton();
		registrationPage.clickNextButton();

		Assert.assertTrue(registrationPage.verifyRegisPatitDetails(name, gender, dateOfBirth, phoNumber),
				"Register Patient Details are not Matching");
		registrationPage.clickPatientDetailsConfirm();
		System.out.println("Patient Details are Registered Sucessfully");
		Assert.assertTrue(regispatdetailsPage.verifyPatientName(name), "Patient Name is Not Matching");
		String PatientID = regispatdetailsPage.getPatientId();
		System.out.println(PatientID);
		commons.setTestPropertyInTestProperties("patient.id", PatientID);

	}

}
