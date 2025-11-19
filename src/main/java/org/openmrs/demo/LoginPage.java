package org.openmrs.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	public void userLoginPage(String userName, String password, String module) {
		driver.findElement(By.id("username")).sendKeys(userName);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.id(module)).click();
		driver.findElement(By.id("loginButton")).click();
	}

	public boolean verifylogoutbutton(String logoutButton) {
		return driver.findElement(By.partialLinkText(logoutButton)).isDisplayed();
	}

	public void clicklogoutbutton(String logoutButton) {
		try {
			Thread.sleep(3000);
		driver.findElement(By.partialLinkText(logoutButton)).click();
		
		}catch(Exception e) {
			System.out.println("");
		}
	}

}
