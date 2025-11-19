package org.openmrs.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class Registrationpage extends BasePage {

	public Registrationpage(WebDriver driver) {
		super(driver);
	}

	public void setUserName(String username) {
		String[] nameArr = username.split(",");
		driver.findElement(By.name("givenName")).sendKeys(nameArr[0]);
		driver.findElement(By.name("familyName")).sendKeys(nameArr[1]);
	}

	public void clickNextButton() {
		driver.findElement(By.id("next-button")).click();
	}

	public void setGender(String gender) {
		Select genderDropDown = new Select(driver.findElement(By.name("gender")));
		genderDropDown.selectByVisibleText(gender);
	}

	public void setDateOfBirth(String dateofbirth) {

		String[] DobArr = dateofbirth.split(",");
		driver.findElement(By.id("birthdateDay-field")).sendKeys(DobArr[0]);
		Select monthDropDown = new Select(driver.findElement(By.id("birthdateMonth-field")));
		monthDropDown.selectByVisibleText(DobArr[1]);
		driver.findElement(By.id("birthdateYear-field")).sendKeys(DobArr[2]);
	}

	public void setAddress(String street, String Locality, String city, String state, String country,
			String postalCode) {
		driver.findElement(By.id("address1")).sendKeys(street);
		driver.findElement(By.id("address2")).sendKeys(Locality);
		driver.findElement(By.id("cityVillage")).sendKeys(city);
		driver.findElement(By.id("stateProvince")).sendKeys(state);
		driver.findElement(By.id("country")).sendKeys(country);
		driver.findElement(By.id("postalCode")).sendKeys(postalCode);
	}
	public void setAdress(String address) {
		String[] StrAddress = address.split(",");
		driver.findElement(By.id("address1")).sendKeys(StrAddress[0]);
		driver.findElement(By.id("address2")).sendKeys(StrAddress[1]);
		driver.findElement(By.id("cityVillage")).sendKeys(StrAddress[2]);
		driver.findElement(By.id("stateProvince")).sendKeys(StrAddress[3]);
		driver.findElement(By.id("country")).sendKeys(StrAddress[4]);
		driver.findElement(By.id("postalCode")).sendKeys(StrAddress[5]);
	}

	public void setPhoneNo(String phoNum) {
		driver.findElement(By.name("phoneNumber")).sendKeys(phoNum);
	}

	public boolean verifyRegisterPatientDetails(String name, String gender, String dateOFBirth, String address,
			String phnNo) {

		String actualName = driver.findElement(By.xpath("//span[contains(text(),'Name: ')]//parent::p")).getText();
		String actualGender = driver.findElement(By.xpath("//span[contains(text(),'Gender: ')]//parent::p")).getText();
		String actualDateofBirth = driver.findElement(By.xpath("//span[contains(text(),'Birthdate: ')]//parent::p"))
				.getText();
		String actualAddress = driver.findElement(By.xpath("//span[contains(text(),'Address: ')]//parent::p"))
				.getText();
		String actualPhoneNumber = driver.findElement(By.xpath("//span[contains(text(),'Phone Number: ')]//parent::p"))
				.getText();

		return actualName.contains(name) && actualGender.contains(gender) && actualDateofBirth.contains(dateOFBirth)
				&& actualAddress.contains(address) && actualPhoneNumber.contains(phnNo);

	}
	public boolean verifyRegisPatitDetails(String name, String gender, String dateOFBirth,
			String phnNo) {

		String actualName = driver.findElement(By.xpath("//span[contains(text(),'Name: ')]//parent::p")).getText();
		String actualGender = driver.findElement(By.xpath("//span[contains(text(),'Gender: ')]//parent::p")).getText();
		String actualDateofBirth = driver.findElement(By.xpath("//span[contains(text(),'Birthdate: ')]//parent::p"))
				.getText();
		
		String actualPhoneNumber = driver.findElement(By.xpath("//span[contains(text(),'Phone Number: ')]//parent::p"))
				.getText();

		return actualName.contains(name) && actualGender.contains(gender) && actualDateofBirth.contains(dateOFBirth)
				&&actualPhoneNumber.contains(phnNo);

	}

	public void clickPatientDetailsConfirm() {
		driver.findElement(By.id("submit")).click();
	}

	public void clickPatientdetailsCancelButoon() {
		driver.findElement(By.id("cancelSubmission")).click();
	}

}
