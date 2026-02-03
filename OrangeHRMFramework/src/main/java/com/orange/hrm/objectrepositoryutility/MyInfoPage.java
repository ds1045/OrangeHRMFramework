package com.orange.hrm.objectrepositoryutility;

import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orange.hrm.generic.webdriverutility.WebDriverUtility;

public class MyInfoPage {
	WebDriver driver;
	WebDriverUtility wLib = new WebDriverUtility();

	public MyInfoPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "firstName")
	private WebElement firstName;

	@FindBy(name = "lastName")
	private WebElement lastName;

	@FindBy(xpath = "//div[.='Employee Id']//input")
	private WebElement empId;

	@FindBy(css = "[type='submit']")
	private WebElement saveBtn;

	@FindBy(css = ".oxd-toast-content--success")
	private WebElement successMsg;

	@FindBy(css = ".oxd-userdropdown-tab")
	private WebElement logoutDropdown;

	@FindBy(linkText = "Logout")
	private WebElement logoutBtn;

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getEmpId() {
		return empId;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getSuccessMsg() {
		return successMsg;
	}

	public WebElement getLogoutDropdown() {
		return logoutDropdown;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}

	public void editMyInfoDetails(String FN, String LN, String empid) throws Throwable {
		Thread.sleep(1000);
		firstName.sendKeys(Keys.CONTROL + "a");
		Thread.sleep(1000);
		firstName.sendKeys(Keys.BACK_SPACE);
		Thread.sleep(1000);
		wLib.passInput(driver, firstName, FN);
		Thread.sleep(1000);
		lastName.sendKeys(Keys.CONTROL + "a");
		Thread.sleep(1000);
		lastName.sendKeys(Keys.BACK_SPACE);
		Thread.sleep(1000);
		wLib.passInput(driver, lastName, LN);
		Thread.sleep(1000);
		empId.sendKeys(Keys.CONTROL + "a");
		Thread.sleep(1000);
		empId.sendKeys(Keys.BACK_SPACE);
		Thread.sleep(1000);
		wLib.passInput(driver, empId, empid);
		wLib.clickOnWebElement(driver, saveBtn);
		logoutDropdown.click();
		logoutBtn.click();
	}

	public void verifyMyInfoDetails(String FN, String LN, String empid) throws Throwable {
		Thread.sleep(3000);
		Assert.assertTrue(firstName.getAttribute("value").contains(FN) && lastName.getAttribute("value").contains(LN)
				&& empId.getAttribute("value").contains(empid));

	}

}
