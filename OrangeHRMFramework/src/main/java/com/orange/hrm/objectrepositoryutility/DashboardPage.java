package com.orange.hrm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orange.hrm.generic.webdriverutility.WebDriverUtility;

public class DashboardPage {
	WebDriver driver;
	WebDriverUtility wLib = new WebDriverUtility();
	
	public DashboardPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Admin")
	private WebElement admin;
	
	@FindBy(linkText = "PIM")
	private WebElement PIM;
	
	@FindBy(linkText = "Recruitment")
	private WebElement recuritment;
	
	@FindBy(linkText = "My Info")
	private WebElement MyInfo;
	
	@FindBy(linkText = "Dashboard")
	private WebElement dashboard;
	
	@FindBy(linkText = "Buzz")
	private WebElement buzz;
	
	@FindBy(css = ".oxd-userdropdown-tab")
	private WebElement logoutDropdown;
	
	@FindBy(linkText = "Logout")
	private WebElement logoutBtn;
	
	public WebElement getAdmin() {
		return admin;
	}
	
	public WebElement getPIM() {
		return PIM;
	}
	
	public WebElement getRecuritment() {
		return recuritment;
	}
	
	public WebElement getMyInfo() {
		return MyInfo;
	}
	
	public WebElement getBuzz() {
		return buzz;
	}
	
	public WebElement getDashboard() {
		return dashboard;
	}
	
	public WebElement getLogoutDropdown() {
		return logoutDropdown;
	}
	
	public WebElement getLogoutBtn() {
		return logoutBtn;
	}
	
	public void Logout() {
		logoutDropdown.click();
		logoutBtn.click();
	}
	
}
