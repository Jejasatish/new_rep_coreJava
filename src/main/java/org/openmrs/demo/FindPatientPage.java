package org.openmrs.demo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FindPatientPage extends BasePage {

	@FindBy(xpath = "//table[@id='patient-search-results-table']//thead//tr//th//div")
	List<WebElement> firstSerachedAllColoumnNameElement;

	public FindPatientPage(WebDriver driver) {
		super(driver);
	}

	public boolean verifyFindPatientPage() {
		return driver.findElement(By.xpath("//div[@id='content']//h2[contains(text(),'Find Patient Record')]"))
				.isDisplayed();
	}

	public void clickFindPatientSearchFeild() {
		driver.findElement(By.id("patient-search")).click();
	}

	public void setFindPatientRecord(String patientId) {
		driver.findElement(By.id("patient-search")).sendKeys(patientId);
	}

	public Map<String, Integer> getFindPatientTableColoumnNameElement() {

		Map<String, Integer> allColoumnNameMap = new HashMap<String, Integer>();

		int i = 1;

		for (WebElement eachElement : firstSerachedAllColoumnNameElement) {
			allColoumnNameMap.put(eachElement.getText().trim(), i);
		}
		return allColoumnNameMap;
	}

	public int getFindPatinetTableCloumnNameIndex(String coloumnName) {
		return getFindPatientTableColoumnNameElement().get(coloumnName);
	}

	public String getFindPatientTableColounValue(String coloumnName) {
		int index = getFindPatinetTableCloumnNameIndex(coloumnName);
		return driver.findElement(By.xpath("//table[@id='patient-search-results-table']/tbody/tr/td[" + index + "]"))
				.getText().trim();
	}

	public void clickFindPatientFirstRecord() {
		try {
			Thread.sleep(3000);
			driver.findElement(By.xpath("//table[@id='patient-search-results-table']//tbody//tr")).click();

		} catch (Exception e) {
			System.out.println("Exception occured while clicking First Record");
		}
	}
}
