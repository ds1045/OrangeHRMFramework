package com.orange.hrm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.orange.hrm.generic.webdriverutility.JavaUtility;
import com.orange.hrm.generic.webdriverutility.WebDriverUtility;

public class AddEmployeePage {
	WebDriver driver;
	JavaUtility jLib = new JavaUtility();
	WebDriverUtility wLib = new WebDriverUtility();
	
	public AddEmployeePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "firstName")
	private WebElement firstName;
	
	@FindBy(name = "lastName")
	private WebElement lastName;
	
	@FindBy(xpath = "//div[.='Employee Id']//input")
	private WebElement empId;
	
	@FindBy(xpath = "//input[@type='checkbox']/..")
	private WebElement createLoginCheckbox;
	
	@FindBy(xpath = "//div[.='Username']//input")
	private WebElement username;
	
	@FindBy(xpath = "//div[.='Password']//input")
	private WebElement password;
	
	@FindBy(xpath = "//div[.='Confirm Password']//input")
	private WebElement confirmPassword;
	
	@FindBy(css = "[type='submit']")
	private WebElement saveBtn;
	
	@FindBy(css = ".oxd-toast-content--success")
	private WebElement successMsg;
	
	@FindBy(linkText = "PIM")
	private WebElement PIMLink;
	
	@FindBy(linkText = "Admin")
	private WebElement adminLink;
	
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
	
	public WebElement getPIMLink() {
		return PIMLink;
	}
	
	public WebElement getAdminLink() {
		return adminLink;
	}
	
	public void addEmployee(String FN, String LN, String UN, String PWD, String CnfPWD) {
		firstName.sendKeys(FN);
		lastName.sendKeys(LN);
		empId.clear();
		empId.sendKeys(String.valueOf(jLib.getRandomNumber()));
		wLib.waitForElementToBeClickable(driver, createLoginCheckbox);
		createLoginCheckbox.click();
		username.sendKeys(UN+jLib.getRandomNumber());
		password.sendKeys(PWD);
		confirmPassword.sendKeys(CnfPWD);
		saveBtn.click();
		Assert.assertTrue(successMsg.getText().contains("Saved"));
		PIMLink.click();
	}
	
}
