package com.orange.hrm.terminationtest;

import org.testng.annotations.Test;

import com.orange.hrm.baseTest.BaseClass;
import com.orange.hrm.objectrepositoryutility.AddTerminationReasonPage;
import com.orange.hrm.objectrepositoryutility.DashboardPage;
import com.orange.hrm.objectrepositoryutility.PIMPage;
import com.orange.hrm.objectrepositoryutility.TerminationPage;

public class AddTerminationReasonTest extends BaseClass{

	@Test(groups = "regressionTest")
	public void addTerminationReasonTest() throws Throwable {

		// Click on PIM Link
		DashboardPage dp = new DashboardPage(driver);
		dp.getPIM().click();

		// Click on Configuration dropdown
		PIMPage pp = new PIMPage(driver);
		pp.getConfigDropdown().click();
		pp.getTerminationLink().click();
		TerminationPage tp = new TerminationPage(driver);
		tp.getAddBtn().click();
		
		// Read test script data from excel file
		String reason = eLib.getDataFromExcel("termination", 1, 2);

		// Enter a reason in Name text field
		AddTerminationReasonPage atrp = new AddTerminationReasonPage(driver);
		atrp.addTerminationReason(reason);

		// Verify whether the reason is added to Termination Reasons
		tp.verifyTerminationReason(reason);

	}

}
