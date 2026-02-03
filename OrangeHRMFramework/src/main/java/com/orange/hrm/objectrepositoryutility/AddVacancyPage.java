package com.orange.hrm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orange.hrm.generic.webdriverutility.WebDriverUtility;

public class AddVacancyPage {
	WebDriver driver;
	WebDriverUtility wLib = new WebDriverUtility();
	
	public AddVacancyPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[.='Vacancy Name']//input")
	private WebElement vacancyNameTF;
	
	@FindBy(xpath = "//div[.='Job Title']/..//i")
	private WebElement jobTitleDropdown;
	
	@FindBy(xpath = "//div[.='Hiring Manager']/..//input")
	private WebElement hiringManagerTF;
	
	@FindBy(xpath = "//div[.='Number of Positions']//input")
	private WebElement noOfPositions;
	
	@FindBy(css = "[type='submit']")
	private WebElement saveBtn;
	
	@FindBy(linkText = "Recruitment")
	private WebElement recruitmentLink;
	
	public WebElement getVacancyNameTF() {
		return vacancyNameTF;
	}
	
	public WebElement getJobTitleDropdown() {
		return jobTitleDropdown;
	}
	
	public WebElement getHiringManagerTF() {
		return hiringManagerTF;
	}
	
	public WebElement getNoOfPositions() {
		return noOfPositions;
	}
	
	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	public WebElement getRecruitmentLink() {
		return recruitmentLink;
	}
	
	public void addVacancy(String vacancyName, String hiringManager, String noOfPos) throws Throwable {
		vacancyNameTF.sendKeys(vacancyName);
		jobTitleDropdown.click();
		Thread.sleep(4000);
		wLib.downKeyPress();
		wLib.downKeyRelease();
		wLib.downKeyPress();
		wLib.downKeyRelease();
		wLib.enterKeyPress();
		wLib.enterKeyRelease();
		hiringManagerTF.sendKeys(hiringManager);
		Thread.sleep(4000);
		wLib.downKeyPress();
		wLib.downKeyRelease();
		wLib.enterKeyPress();
		wLib.enterKeyRelease();
		noOfPositions.sendKeys(noOfPos);
		saveBtn.click();
		recruitmentLink.click();
	}
}
