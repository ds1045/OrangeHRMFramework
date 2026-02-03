package com.orange.hrm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orange.hrm.generic.webdriverutility.WebDriverUtility;

public class AddUserPage {
	WebDriver driver;
	WebDriverUtility wLib = new WebDriverUtility();
	
	public AddUserPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[.='User Role']/..//div[@tabindex='0']")
	private WebElement userRoleDropdown;
	
	@FindBy(xpath = "//div[.='Employee Name']//input")
	private WebElement empNameTF;
	
	@FindBy(xpath = "//div[.='Status']/..//div[@tabindex='0']")
	private WebElement statusDropdown;
	
	@FindBy(xpath = "//div[.='Username']//input")
	private WebElement usernameTF;
	
	@FindBy(xpath = "//div[.='Password']//input")
	private WebElement passwordTF;
	
	@FindBy(xpath = "//div[.='Confirm Password']//input")
	private WebElement confirmPasswordTF;
	
	@FindBy(css = "[type='submit']")
	private WebElement saveBtn;
	
	@FindBy(css = ".oxd-toast-content--success")
	private WebElement successMsg;
	
	@FindBy(linkText = "Admin")
	private WebElement adminLink;
	
	public WebElement getUserRoleDropdown() {
		return userRoleDropdown;
	}
	
	public WebElement getEmpNameTF() {
		return empNameTF;
	}
	
	public WebElement getStatusDropdown() {
		return statusDropdown;
	}
	
	public WebElement getUsernameTF() {
		return usernameTF;
	}
	
	public WebElement getPasswordTF() {
		return passwordTF;
	}
	
	public WebElement getConfirmPasswordTF() {
		return confirmPasswordTF;
	}
	
	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	public WebElement getSuccessMsg() {
		return successMsg;
	}
	
	public WebElement getAdminLink() {
		return adminLink;
	}
	
	public void addUser(String empName, String UN, String PWD, String CNFPWD) throws Throwable {
		userRoleDropdown.click();
		wLib.downKeyPress();
		wLib.downKeyRelease();
		wLib.downKeyPress();
		wLib.downKeyRelease();
		wLib.enterKeyPress();
		wLib.enterKeyRelease();
		empNameTF.sendKeys(empName);
		Thread.sleep(3000);
		wLib.downKeyPress();
		wLib.downKeyRelease();
		wLib.enterKeyPress();
		wLib.enterKeyRelease();
		statusDropdown.click();
		wLib.downKeyPress();
		wLib.downKeyRelease();
		wLib.enterKeyPress();
		wLib.enterKeyRelease();
		usernameTF.sendKeys(UN);
		passwordTF.sendKeys(PWD);
		confirmPasswordTF.sendKeys(CNFPWD);
		saveBtn.click();
		wLib.waitAndClick(driver, adminLink);
	}
	
	
}
