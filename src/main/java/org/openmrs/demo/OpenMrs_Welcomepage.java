package org.openmrs.demo;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenMrs_Welcomepage {

	public static WebDriver driver;

	public static void NavigatetoOpemMrsPage() {
		System.setProperty("webdriver.chrome.driver",
				System.getProperty("user.dir") + "//src//main//resources//drivers//140//chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.navigate().to("https://o2.openmrs.org/openmrs/login.htm");

	}

	public static void main(String[] args) {

		NavigatetoOpemMrsPage();

		LoginPage loginPage = new LoginPage(driver);
		HomePage homePage = new HomePage(driver);
		Registrationpage registrationPage = new Registrationpage(driver);
		RegistrationPatientDetailsPage regispatdetailsPage = new RegistrationPatientDetailsPage(driver);
		CommonsPage commons = new CommonsPage(driver);
		FindPatientPage findpatientpage = new FindPatientPage(driver);
		StartActiveVisits startActiveVisits = new StartActiveVisits(driver);
		DeletePatientPage deletePatientPage = new DeletePatientPage(driver);

		loginPage.userLoginPage("Admin", "Admin123", "Registration Desk");
		
		if (homePage.verifyHomePage("Home")) {
			System.out.println("User Login Sucessfully");
			System.out.println("---------------Patient Registration---------------------");
			if (homePage.verifyTile("Register a patient")) {
				homePage.clickRegisterTile("Register a patient");
				if (homePage.verifyRegisterPage("Register a patient")) {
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

					if (registrationPage.verifyRegisterPatientDetails("Satish", "Male", "July", "Hyderabad",
							"987654321")) {
						registrationPage.clickPatientDetailsConfirm();
						System.out.println("Patient Details are Registered Sucessfully");
						if (regispatdetailsPage.verifyPatientName("Satish")) {
							String PatientID = regispatdetailsPage.getPatientId();
							System.out.println(PatientID);
							commons.setTestPropertyInTestProperties("patient.id", PatientID);

							System.out.println("------------Find Patient---------------");
							if (homePage.verifyHomeButton()) {
								homePage.clickHomeButton();
								if (homePage.verifyTile("Find Patient Record")) {
									homePage.clickFindPatientTile("Find Patient Record");
									if (findpatientpage.verifyFindPatientPage()) {
										findpatientpage.clickFindPatientSearchFeild();
										findpatientpage.setFindPatientRecord(PatientID);
										findpatientpage.getFindPatientTableColounValue("Identifier")
												.contains(PatientID);
										findpatientpage.clickFindPatientFirstRecord();
										String actualPatientID = regispatdetailsPage.getPatientId();
										if (actualPatientID.equals(PatientID)) {
											System.out.println("Find patient Record Sucessfully");
											System.out.println("------------Start Visits Page---------------");

											if (startActiveVisits.verifyStartVisitPage()) {
												startActiveVisits.clickStartVisitsButton();
												if (startActiveVisits.verifyStartAVisitPopUpWindow()) {
													startActiveVisits.clickConfirmStartAVisits();
													if (startActiveVisits.verifyEndVisitPage()) {
														startActiveVisits.clickAttachementButton();
														if (startActiveVisits.verifyDropDownBox()) {
															startActiveVisits.clickDropDownBox();
															startActiveVisits.getFileFromPopUpWindow("TestUpload.txt");
															startActiveVisits.clickTextArea();
															startActiveVisits.setTextArea("TestUpload.txt");
															startActiveVisits.clickUploadFileButton();
															if (startActiveVisits
																	.verifyConfirmUploadFile("TestUpload.txt")) {
																System.out.println("Patient File Uploaded Sucessfully");
																System.out.println(
																		"------------Delete Patient---------------");
																homePage.clickHomeButton();
																if (homePage.verifyTile("Find Patient Record")) {
																	homePage.clickFindPatientTile("Find Patient Record");
																	if (findpatientpage.verifyFindPatientPage()) {
																		findpatientpage.clickFindPatientSearchFeild();
																		findpatientpage.setFindPatientRecord(PatientID);
																		findpatientpage
																				.getFindPatientTableColounValue(
																						"Identifier")
																				.contains(PatientID);
																		findpatientpage.clickFindPatientFirstRecord();
																		if (deletePatientPage
																				.verifyGeneralActionOption()) {
																			deletePatientPage
																					.clickDeletePatientOption();
																			if (deletePatientPage.verifyReasonField()) {
																				deletePatientPage
																						.clickReasonTextAreaBox();
																				deletePatientPage
																						.setReasonInTextAreaBox(
																								"Others");
																				deletePatientPage
																						.clickConfirmToDeletePatinetRecord();
																				findpatientpage
																						.clickFindPatientSearchFeild();
																				findpatientpage.setFindPatientRecord(PatientID);
																				findpatientpage.getFindPatientTableColounValue("Identifier").contains(PatientID);
																				if (deletePatientPage.verifyDeletePatientRecordID()) {
																					System.out.println("Patient Record Deleted Sucessfully");

																				} else {

																				}

																			} else {
																				System.out.println(
																						"Reason Feild Option is visible");
																				deletePatientPage
																						.clickCancelToDeletePatinetRecord();
																			}
																		} else {
																			System.out.println(
																					"General Action Option is visible");
																		}

																	} else {

																	}

																} else {

																}

															} else {
																System.out.println("Patient File Upload Failed");
															}

														} else {

														}
													} else {

													}

												} else {

												}

											} else {

											}

										} else {
											System.out.println("Searched Patient Record Failed");
										}

									} else {

									}

								} else {

								}

							} else {

							}

						} else {
							System.out.println("patient Name is Not Matching the Record");
						}

					} else {
						registrationPage.clickPatientdetailsCancelButoon();
					}
				} else {
					System.out.println("Register Patient Page not Displayed");
				}
			} else {
				System.out.println("User Login Failed");
			}

		}

	}
}
