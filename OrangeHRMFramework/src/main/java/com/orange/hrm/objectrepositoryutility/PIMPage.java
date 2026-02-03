package com.orange.hrm.objectrepositoryutility;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orange.hrm.generic.webdriverutility.WebDriverUtility;

public class PIMPage {
	WebDriver driver;
	WebDriverUtility wLib = new WebDriverUtility();
	
	public PIMPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = ".bi-chevron-down")
	private WebElement configDropdown;
	
	@FindBy(linkText = "Termination Reasons")
	private WebElement terminationLink;
	
	@FindBy(xpath = "//div[.='Employee Name']//input")
	private WebElement empNameTF;
	
	@FindBy(css = "[type='submit']")
	private WebElement searchBtn;
	
	@FindBy(xpath = "//button[contains(.,'Add')]")
	private WebElement addBtn;
	
	@FindBy(xpath = "//span[contains(.,'Record Found')]")
	private WebElement record;
	
	@FindBy(linkText = "Add Employee")
	private WebElement addEmpLink;
	
	public WebElement getConfigDropdown() {
		return configDropdown;
	}
	
	public WebElement getTerminationLink() {
		return terminationLink;
	}
	
	public WebElement getAddEmpLink() {
		return addEmpLink;
	}
	
	public WebElement getEmpNameTF() {
		return empNameTF;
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
	
	public void searchEmp(String empName) throws Throwable {
		empNameTF.sendKeys(empName);
		Thread.sleep(5000);
		wLib.downKeyPress();
		wLib.downKeyRelease(); 
		wLib.enterKeyPress();
		wLib.enterKeyRelease();
		searchBtn.click();		
		Assert.assertTrue(record.getText().contains("1"));
	}
	
}
