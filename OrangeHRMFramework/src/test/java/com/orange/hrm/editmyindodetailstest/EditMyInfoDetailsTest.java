package com.orange.hrm.editmyindodetailstest;

import org.testng.annotations.Test;

import com.orange.hrm.baseTest.BaseClass;
import com.orange.hrm.objectrepositoryutility.DashboardPage;
import com.orange.hrm.objectrepositoryutility.LoginPage;
import com.orange.hrm.objectrepositoryutility.MyInfoPage;

public class EditMyInfoDetailsTest extends BaseClass{

	@Test(groups = "smokeTest")
	public void editMyInfoTest() throws Throwable {
		
		// Click on My Info Link
		DashboardPage dp = new DashboardPage(driver);
		dp.getMyInfo().click();

		// Read test script data from excel file
		String fn = eLib.getDataFromExcel("myinfo", 1, 2);
		String ln = eLib.getDataFromExcel("myinfo", 1, 3);
		String empid = eLib.getDataFromExcel("myinfo", 1, 4);
		
		// Edit First Name, Last Name and Employee ID
		MyInfoPage mip = new MyInfoPage(driver);
		mip.editMyInfoDetails(fn, ln, empid);
		
		// Login with valid credentials (UN & PWD) again
		LoginPage lp = new LoginPage(driver);
		String un = fLib.getDataFromPropertiesFile("username");
		String pwd = fLib.getDataFromPropertiesFile("password");
		lp.LoginAgain(un, pwd);

		// Verify that edited details are updated
		dp.getMyInfo().click();
		mip.verifyMyInfoDetails(fn, ln, empid);
		
	}

}
