package org.openmrs.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DeletePatientPage extends BasePage {

	public DeletePatientPage(WebDriver driver) {
		super(driver);
	}

	public boolean verifyGeneralActionOption() {
		return driver.findElement(By.xpath("//ul//h3[contains(text(),'General Actions')]")).isDisplayed();
	}

	public void clickDeletePatientOption() {
		driver.findElement(By.xpath("//ul[@class='float-left']//div[contains(text(),'Delete Patient')]")).click();
	}

	public boolean verifyReasonField() {
		return driver.findElement(By.xpath("//label[contains(text(),'Reason: ')]")).isDisplayed();
	}

	public void clickReasonTextAreaBox() {
		driver.findElement(By.id("delete-reason")).click();
	}

	public void setReasonInTextAreaBox(String reason) {
		driver.findElement(By.id("delete-reason")).sendKeys(reason);
	}

	public void clickConfirmToDeletePatinetRecord() {
		try {
			Thread.sleep(5000);
			driver.findElement(
					By.xpath("//div[@id='delete-patient-creation-dialog']//button[contains(text(),'Confirm')]"))
					.click();
		} catch (Exception e) {
			System.out.println("Exception occured while Confirming the Delete Patient: " + e.getMessage());

		}
	}

	public void clickCancelToDeletePatinetRecord() {
		driver.findElement(By.xpath("//div[@id='delete-patient-creation-dialog']//button[contains(text(),'Cancel')]"))
				.click();
	}

	public boolean verifyDeletePatientRecordID() {
		return driver.findElement(By.xpath("//tbody//td[contains(text(),'No matching records found')]")).isDisplayed();
	}

}
