package com.ui.playground;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class RegistrationFormAutomation {

	public static void main(String[] args) {
		WebDriver wd = new ChromeDriver();
		wd.get("http://uiplayground.techwithjatin.com");
		wd.manage().window().maximize();

		By firstNameTextBoxLocator = By.xpath("//input[@data-testid='input-first-name']");
		WebElement firstNameTextBox = wd.findElement(firstNameTextBoxLocator);
		firstNameTextBox.sendKeys("Prashant");

		By lastNameTextBoxLocator = By.xpath("//input[@data-testid='input-last-name']");
		WebElement lastNameTextBox = wd.findElement(lastNameTextBoxLocator);
		lastNameTextBox.sendKeys("Pethe");

		By emailTextBoxLocator = By.xpath("//input[@data-testid='input-email-reg']");
		WebElement emailTextBox = wd.findElement(emailTextBoxLocator);
		emailTextBox.sendKeys("test@test.com");

		By passwordTextBoxLocator = By.xpath("//input[@data-testid='input-password']");
		WebElement passwordTextBox = wd.findElement(passwordTextBoxLocator);
		passwordTextBox.sendKeys("test1234");

		By phoneNumberTextBoxLocator = By.xpath("//input[@data-testid='input-phone']");
		WebElement phoneNumberTextBox = wd.findElement(phoneNumberTextBoxLocator);
		phoneNumberTextBox.sendKeys("test@test.com");

		By maleRadioButtonLocator = By.xpath("//input[@value='Male']");
		WebElement maleRadioButton = wd.findElement(maleRadioButtonLocator);
		maleRadioButton.click();

		By termsAndConditionsCheckBoxLocator = By.xpath("//input[@type='checkbox']");
		WebElement termsAndConditionsCheckBox = wd.findElement(termsAndConditionsCheckBoxLocator);
		termsAndConditionsCheckBox.click();

		By dateCalendarLocator = By.xpath("//input[@type='date']");
		WebElement dateCalendar = wd.findElement(dateCalendarLocator);
		dateCalendar.sendKeys("19");
		dateCalendar.sendKeys("09");
		dateCalendar.sendKeys("1991");

		By countrySelectDropdownLocator = By.xpath("//select[@data-testid='input-country']");
		WebElement countrySelectDropdown = wd.findElement(countrySelectDropdownLocator);

		Select select = new Select(countrySelectDropdown);
		select.selectByValue("India");
		
		By registerButtonLocator = By.tagName("button");
		WebElement registerButton = wd.findElement(registerButtonLocator);
		registerButton.click();
		
		By registrationMessageLocator = By.xpath("//div[@data-testid='registration-success']/div[2]");
		WebElement registrationMessage = wd.findElement(registrationMessageLocator);
		System.out.println(registrationMessage.getText());
		
		By successNameLocator = By.xpath("//strong[@data-testid='success-name']");
		WebElement successName = wd.findElement(successNameLocator);
		System.out.println(successName.getText());
		
		wd.quit();

	}

}
