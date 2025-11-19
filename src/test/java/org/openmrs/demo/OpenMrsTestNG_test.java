package org.openmrs.demo;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class OpenMrsTestNG_test extends TestNGBaseClass {

	@Test(groups = { "SmokeTest", "SanityTest", "RegressionTest" },priority = 0)
	@Parameters({ "UserName", "Password" })
	public void registration(String userName, String Password) {
		System.out.println("Registration");
		System.out.println("UserName: " + userName);
		System.out.println("Password: " + Password);
		Assert.assertEquals(true, true);
	}

	@Test(groups = { "SanityTest", "RegressionTest" },priority = 1)
	public void findPatient() {
		System.out.println("FindPatient");
		Assert.assertEquals(true, true);
	}

	@Test(groups = "RegressionTest",priority = 2)
	public void ActivateVisitsAndAttachments() {
		System.out.println("ActivateVisits");
		Assert.assertEquals(true, true);
	}

	@Test(groups = "RegressionTest",priority = 3)
	public void deletePatient() {
		System.out.println("deletePatient");
		Assert.assertEquals(true, true);
	}

}
