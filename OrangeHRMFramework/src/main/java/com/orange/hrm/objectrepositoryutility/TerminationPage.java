package com.orange.hrm.objectrepositoryutility;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TerminationPage {
	WebDriver driver;
	
	public TerminationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[contains(.,'Add')]")
	private WebElement addBtn;
	
	@FindBy(css = ".oxd-table-card")
	private List<WebElement> reasons;
	
	public WebElement getAddBtn() {
		return addBtn;
	}
	
	public List<WebElement> getReasons() {
		return reasons;
	}
	
	public void verifyTerminationReason(String reason) {
		for (WebElement webElement : reasons) {
			if(webElement.getText().contains(reason))
				System.out.println("Termination Reason added successfully");
		}
	}
}
