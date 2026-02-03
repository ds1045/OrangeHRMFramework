package com.orange.hrm.objectrepositoryutility;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orange.hrm.generic.webdriverutility.WebDriverUtility;

public class AdminPage {
	WebDriver driver;
	WebDriverUtility wLib = new WebDriverUtility();
	public AdminPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[.='Username']//input")
	private WebElement usernameTF;
	
	@FindBy(xpath = "//div[.='User Role']/..//i")
	private WebElement userRoleDropdown;
	
	@FindBy(xpath = "//div[.='Employee Name']/..//input")
	private WebElement empNameTF;
	
	@FindBy(xpath = "//div[.='Status']/..//i")
	private WebElement statusDropdown;
	
	@FindBy(linkText = "PIM")
	private WebElement PIMLink;
	
	@FindBy(css = "[type='submit']")
	private WebElement searchBtn;
	
	@FindBy(xpath = "//button[contains(.,'Add')]")
	private WebElement addBtn;
	
	@FindBy(xpath = "//span[contains(.,'Record Found')]")
	private WebElement record;
	
	public WebElement getUsernameTF() {
		return usernameTF;
	}
	
	public WebElement getUserRoleDropdown() {
		return userRoleDropdown;
	}
	
	public WebElement getEmpNameTF() {
		return empNameTF;
	}
	
	public WebElement getStatusDropdown() {
		return statusDropdown;
	}
	
	public WebElement getSearchBtn() {
		return searchBtn;
	}
	
	public WebElement getAddBtn() {
		return addBtn;
	}
	
	public WebElement getRecord() {
		return record;
	}
	
	public WebElement getPIMLink() {
		return PIMLink;
	}
	
	public void searchEmp(String UN, String empName) throws Throwable {
		usernameTF.sendKeys(UN);
		searchBtn.click();
		Assert.assertTrue(record.getText().contains("1"));
	}
	
	public void searchEmpUserRole(String UN) {
		usernameTF.sendKeys(UN);
		searchBtn.click();
		Assert.assertTrue(record.getText().contains("1"));
	}
	
}
