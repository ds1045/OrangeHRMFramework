package com.orange.hrm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.orange.hrm.generic.webdriverutility.WebDriverUtility;

public class BuzzPage {
	WebDriver driver;
	WebDriverUtility wLib = new WebDriverUtility();
	
	public BuzzPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "[placeholder=\"What's on your mind?\"]")
	private WebElement postTF;
	
	@FindBy(css = "[type='submit']")
	private WebElement postBtn;
	
	@FindBy(css = ".oxd-toast-content--success")
	private WebElement successMsg;
	
	@FindBy(linkText = "Buzz")
	private WebElement buzzLink;
	
	@FindBy(css = ".orangehrm-buzz-post-body")
	private WebElement postText;
	
	public WebElement getPostTF() {
		return postTF;
	}
	
	public WebElement getPostBtn() {
		return postBtn;
	}
	
	public WebElement getSuccessMsg() {
		return successMsg;
	}
	
	public WebElement getBuzzLink() {
		return buzzLink;
	}
	
	public WebElement getPostText() {
		return postText;
	}
	
	public void postInBuzz(String post) {
		postTF.sendKeys(post);
		postBtn.click();
		Assert.assertTrue(successMsg.getText().contains("Saved"));
	    wLib.waitAndClick(driver, buzzLink);
		Assert.assertTrue(postText.getText().contains(post));
	}
	
}
