package org.openmrs.demo;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class StartActiveVisits extends BasePage {

	public StartActiveVisits(WebDriver driver) {
		super(driver);
	}

	public boolean verifyStartVisitPage() {
		return driver.findElement(By.xpath("//h3[contains(text(),'General Actions')]")).isDisplayed();
	}

	public void clickStartVisitsButton() {
		driver.findElement(By.xpath("//div[contains(text(),'Start Visit')]")).click();
	}

	public boolean verifyStartAVisitPopUpWindow() {
		return driver.findElement(By.xpath("//h3[contains(text(),'Start a visit')]")).isDisplayed();
	}

	public void clickConfirmStartAVisits() {
		driver.findElement(By.xpath("//div[@class='dialog simplemodal-data']//button[contains(text(),'Confirm')]"))
				.click();
	}

	public boolean verifyEndVisitPage() {
		return driver
				.findElement(By.xpath("//div[@class='visit-actions active-visit']//ancestor::a[text()=' End Visit']"))
				.isDisplayed();

	}

	public void clickAttachementButton() {
		driver.findElement(By.xpath("//div[@class='visit-actions active-visit']//ancestor::a[text()=' Attachments']"))
				.click();
	}

	public boolean verifyDropDownBox() {
		return driver.findElement(By.xpath("//div[text()='Click or drop a file here.']")).isDisplayed();
	}

	public void clickDropDownBox() {
		try {
			driver.findElement(By.xpath("//div[text()='Click or drop a file here.']")).click();
			Thread.sleep(5000);
		} catch (Exception e) {
			System.out.println("Exception occured during the DropDownClick" + e.getMessage());
		}
	}

	public void getFileFromPopUpWindow(String filePath) {
		try {
			Robot robot = new Robot();
			StringSelection strSelection = new StringSelection(filePath);
			Toolkit.getDefaultToolkit().getSystemClipboard().getContents(strSelection);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyRelease(KeyEvent.VK_V);
			Thread.sleep(5000);

			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(5000);

		} catch (Exception e) {
			System.out.println("Exception occured during fileUpload from window" + e.getMessage());
		}

	}

	public void clickTextArea() {
		driver.findElement(By.cssSelector("textarea[placeholder='Enter a caption']")).click();
	}

	public void setTextArea(String caption) {
		driver.findElement(By.cssSelector("textarea[placeholder='Enter a caption']")).sendKeys(caption);
	}

	public void clickUploadFileButton() {
		driver.findElement(By.xpath("//button[text()='Upload file']")).click();
	}

	public boolean verifyConfirmUploadFile(String fileCaption) {
		return driver
				.findElement(By.xpath("//div[@class='ng-scope']//parent::p[contains(text(),'" + fileCaption + "')]"))
				.isDisplayed();
	}

}
