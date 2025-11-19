package org.openmrs.demo;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;

public class CommonsPage extends BasePage {
	public CommonsPage(WebDriver driver) {
		super(driver);
	}

	Properties testproperties = new Properties();
	String filePath = System.getProperty("user.dir") + "//src//main//resources//testProperties";

	public void setTestPropertyInTestProperties(String propertyName, String propertyValuee) {
		try {
			FileInputStream fis = new FileInputStream(new File(filePath));
			testproperties.load(fis);
			testproperties.setProperty(propertyName, propertyValuee);
			FileOutputStream fos = new FileOutputStream(new File(filePath));
			testproperties.store(fos, "Updated By User");

		} catch (Exception e) {
			System.out.println("Exception occures while seting the properties in testproperty" + e.getMessage());
		}

	}

	public String getTestPropertyFromTestProperties(String propertyName) {
		String propertyValuee = null;
		try {

			FileInputStream fis = new FileInputStream(new File(filePath));
			testproperties.load(fis);

			propertyValuee = testproperties.getProperty(propertyName);

		} catch (Exception e) {
			System.out.println("Exception occures While geting the properties from testproperty" + e.getMessage());
		}
		return propertyValuee;

	}

}
