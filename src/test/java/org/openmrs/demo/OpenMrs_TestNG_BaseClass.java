package org.openmrs.demo;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

public class OpenMrs_TestNG_BaseClass {

	public WebDriver driver;
	public LoginPage loginPage;
	public HomePage homePage;
	public Registrationpage registrationPage;
	public RegistrationPatientDetailsPage regispatdetailsPage;
	public CommonsPage commons;
	public FindPatientPage findpatientpage;
	public StartActiveVisits startActiveVisits;
	public DeletePatientPage deletePatientPage;

	@BeforeSuite(alwaysRun = true)
	public void beforesuite() {
		System.setProperty("webdriver.chrome.driver",
				System.getProperty("user.dir") + "//src//main//resources//drivers//140//chromedriver.exe");
	}

	@BeforeTest(alwaysRun = true)
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.navigate().to("https://o2.openmrs.org/openmrs/login.htm");

	}

	@BeforeClass(alwaysRun = true)
	public void beforeclass() {
		loginPage = new LoginPage(driver);
		homePage = new HomePage(driver);
		registrationPage = new Registrationpage(driver);
		regispatdetailsPage = new RegistrationPatientDetailsPage(driver);
		commons = new CommonsPage(driver);
		findpatientpage = new FindPatientPage(driver);
		startActiveVisits = new StartActiveVisits(driver);
		deletePatientPage = new DeletePatientPage(driver);
	}

	@BeforeMethod(alwaysRun = true)
	@Parameters({ "UserName", "Password", "Module" })
	public void beforeMethod(String userName, String password, String module) {
		try {
			loginPage.userLoginPage(userName, password, module);
		} catch (Exception e) {
			System.out.println("Exception occured while verifying the LoginPage");
		}
	}

	@AfterMethod(alwaysRun = true)
	public void afterMethod() {
		try {
			Assert.assertTrue(loginPage.verifylogoutbutton("Logout"));
			loginPage.clicklogoutbutton("Logout");
			Thread.sleep(2000);

		} catch (Exception e) {
			System.out.println("Exception occured while application logout: " + e.getMessage());
		}
	}

	@AfterClass(alwaysRun = true)
	public void afterclass() {
		loginPage = null;
		homePage = null;
		registrationPage = null;
		regispatdetailsPage = null;
		commons = null;
		findpatientpage = null;
		startActiveVisits = null;
		deletePatientPage = null;
	}

	@AfterTest(alwaysRun = true)
	public void aftertest() {
		driver.quit();
	}

	@AfterSuite(alwaysRun = true)
	public void aftersuite() {
		System.out.println("Test Ended");
	}

	@DataProvider(name="RegisterPatientData")
	public Iterator<String[]> registerPatientData() {
		List<String[]> testData = ExcelUtils.readDataFromExcel(
				System.getProperty("user.dir") + commons.getTestPropertyFromTestProperties("test.data.excel.file"),
				"RegisterPatientDetails");
		return testData.iterator();
	}
	@DataProvider(name = "TestDataProvider")
	public Iterator<Object[]>testDataProvider(Method method){
		method.getName();	
		return null;
	}
	

}
