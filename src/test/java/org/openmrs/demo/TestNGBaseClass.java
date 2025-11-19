package org.openmrs.demo;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class TestNGBaseClass {

	@BeforeSuite(alwaysRun = true)
	public void beforesuite() {
		System.out.println("This is BeforeSuite");
	}

	@BeforeTest(alwaysRun = true)
	public void beforeTest() {
		System.out.println("This is BeforeTest");
	}

	@BeforeClass(alwaysRun = true)
	public void beforeclass() {
		System.out.println("This is BeforeClass");
	}

	@BeforeMethod(alwaysRun = true)
	public void beforeMethod() {
		System.out.println("This is BeforeMethod");
	}

	@AfterMethod(alwaysRun = true)
	public void afterMethod() {
		System.out.println("This is AfterMethod");
	}

	@AfterClass(alwaysRun = true)
	public void afterclass() {
		System.out.println("This is Afterclass");
	}

	@AfterTest(alwaysRun = true)
	public void aftertest() {
		System.out.println("This is AfterTest");
	}

	@AfterSuite(alwaysRun = true)
	public void aftersuite() {
		System.out.println("This is AfterSuite");
	}

}