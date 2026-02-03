package com.orange.hrm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddTerminationReasonPage {
	WebDriver driver;
	
	public AddTerminationReasonPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[.='Name']//input")
	private WebElement nameTF;
	
	@FindBy(css = "[type='submit']")
	private WebElement saveBtn;
	
	public WebElement getNameTF() {
		return nameTF;
	}
	
	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	public void addTerminationReason(String reason) {
		nameTF.sendKeys(reason);
		saveBtn.click();
	}
}
