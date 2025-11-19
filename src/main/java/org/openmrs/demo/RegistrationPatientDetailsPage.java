package org.openmrs.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPatientDetailsPage extends BasePage {

	public RegistrationPatientDetailsPage(WebDriver driver) {
		super(driver);
	}

	public boolean verifyPatientName(String name) {
		return driver.findElement(By.xpath("//em[text()='Given']//preceding-sibling::span")).getText().trim().contains(name.split(",")[0].trim());
		}

	public String getPatientId() {
		return driver.findElement(By.xpath("//em[text()='Patient ID']//following-sibling::span")).getText().trim();
	}

}
