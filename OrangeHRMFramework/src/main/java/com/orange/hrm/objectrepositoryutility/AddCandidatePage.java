package com.orange.hrm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orange.hrm.generic.webdriverutility.WebDriverUtility;

public class AddCandidatePage {
	WebDriver driver;
	WebDriverUtility wLib = new WebDriverUtility();
	
	public AddCandidatePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "firstName")
	private WebElement firstName;
	
	@FindBy(name = "lastName")
	private WebElement lastName;
	
	@FindBy(xpath = "//div[.='Vacancy']/..//div[@tabindex='0']")
	private WebElement vacancyDropdown;
	
	@FindBy(xpath = "//div[.='Email']/..//input")
	private WebElement emailTF;
	
	@FindBy(css = "[type='submit']")
	private WebElement saveBtn;
	
	@FindBy(linkText = "Recruitment")
	private WebElement recruitmentLink;
	
	public WebElement getFirstName() {
		return firstName;
	}
	
	public WebElement getLastName() {
		return lastName;
	}
	
	public WebElement getVacancyDropdown() {
		return vacancyDropdown;
	}
	
	public WebElement getEmailTF() {
		return emailTF;
	}
	
	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	public WebElement getRecruitmentLink() {
		return recruitmentLink;
	}
	
	public void addCandidateName(String FN, String LN, String email) throws Throwable {
		firstName.sendKeys(FN);
		lastName.sendKeys(LN);
		vacancyDropdown.click();
		Thread.sleep(2000);
		wLib.downKeyPress();
		wLib.downKeyRelease();
		wLib.enterKeyPress();
		wLib.enterKeyRelease();
		emailTF.sendKeys(email);
		saveBtn.click();
		recruitmentLink.click();
	}
	
}
