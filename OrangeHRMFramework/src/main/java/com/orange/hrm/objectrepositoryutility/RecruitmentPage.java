package com.orange.hrm.objectrepositoryutility;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orange.hrm.generic.webdriverutility.WebDriverUtility;

public class RecruitmentPage {
	WebDriver driver;
	WebDriverUtility wLib = new WebDriverUtility();
	
	public RecruitmentPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Candidates")
	private WebElement candidatesLink;
	
	@FindBy(linkText = "Vacancies")
	private WebElement vacanciesLink;
	
	@FindBy(xpath = "//div[.='Job Title']/..//div[@tabindex='0']")
	private WebElement jobTitleDropdown;
	
	@FindBy(xpath = "//div[.='Vacancy']/..//div[@tabindex='0']")
	private WebElement vacancyDropdown;
	
	@FindBy(xpath = "//div[.='Hiring Manager']/..//div[@tabindex='0']")
	private WebElement hiringManagerDropdown;
	
	@FindBy(xpath = "//div[.='Status']/..//div[@tabindex='0']")
	private WebElement statusDropdown;
	
	@FindBy(xpath = "//div[.='Candidate Name']//input")
	private WebElement candidateName;
	
	@FindBy(css = "[type='submit']")
	private WebElement searchBtn;
	
	@FindBy(xpath = "//button[contains(.,'Add')]")
	private WebElement addBtn;
	
	@FindBy(xpath = "//span[contains(.,'Record Found')]")
	private WebElement record;
	
	public WebElement getCandidatesLink() {
		return candidatesLink;
	}
	
	public WebElement getVacanciesLink() {
		return vacanciesLink;
	}
	
	public WebElement getJobTitleDropdown() {
		return jobTitleDropdown;
	}
	
	public WebElement getVacancyDropdown() {
		return vacancyDropdown;
	}
	
	public WebElement getHiringManagerDropdown() {
		return hiringManagerDropdown;
	}
	
	public WebElement getStatusDropdown() {
		return statusDropdown;
	}
	
	public WebElement getCandidateName() {
		return candidateName;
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
	
	public void verifyCandidateName(String LN) throws Throwable {
		candidatesLink.click();
		candidateName.sendKeys(LN);
		Thread.sleep(4000);
		wLib.downKeyPress();
		wLib.downKeyRelease();
		wLib.enterKeyPress();
		wLib.enterKeyRelease();
		searchBtn.click();
		Assert.assertTrue(record.getText().contains("1"));
	}
	
	public void verifyVacancy() throws Throwable {
		vacanciesLink.click();
		Robot robot = new Robot();
		jobTitleDropdown.click();
		Thread.sleep(2000);
		wLib.downKeyPress();
		wLib.downKeyRelease();
		wLib.downKeyPress();
		wLib.downKeyRelease();
		wLib.enterKeyPress();
		wLib.enterKeyRelease();
		vacancyDropdown.click();
		Thread.sleep(2000);
		robot.keyPress(KeyEvent.VK_A);
		robot.keyRelease(KeyEvent.VK_A);
		wLib.downKeyPress();
		wLib.downKeyRelease();
		wLib.enterKeyPress();
		wLib.enterKeyRelease();
		hiringManagerDropdown.click();
		Thread.sleep(2000);
		wLib.downKeyPress();
		wLib.downKeyRelease();
		wLib.enterKeyPress();
		wLib.enterKeyRelease();
		statusDropdown.click();
		Thread.sleep(2000);
		wLib.downKeyPress();
		wLib.downKeyRelease();
		wLib.enterKeyPress();
		wLib.enterKeyRelease();
		searchBtn.click();
		Assert.assertTrue(record.getText().contains("1"));
	}
	
}
