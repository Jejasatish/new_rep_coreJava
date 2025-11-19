package org.openmrs.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
	}

	public boolean verifyHomePage(String pageName) {
		return driver.getTitle().trim().equalsIgnoreCase(pageName)
				&& driver.findElement(By.partialLinkText("Logout")).isDisplayed();
	}

	public boolean verifyTile(String tileName) {
		return driver.findElement(By.partialLinkText(tileName)).isDisplayed();
	}

	public void clickRegisterTile(String tileName) {
		driver.findElement(By.partialLinkText(tileName)).click();
	}

	public void clickFindPatientTile(String tileName) {
		driver.findElement(By.partialLinkText(tileName)).click();
	}

	public boolean verifyRegisterPage(String registerPage) {
		return driver.findElement(By.xpath("//h2[contains(text(),'" + registerPage + "')]")).isDisplayed();
	}

	public boolean verifyHomeButton() {
		return driver.findElement(By.xpath("//i[@class='icon-home small']")).isDisplayed();
	}

	public void clickHomeButton() {
		driver.findElement(By.xpath("//i[@class='icon-home small']")).click();
	}
	public boolean verifyloginPage(String pageName) {
		return driver.getTitle().trim().equalsIgnoreCase(pageName);
	}

}
