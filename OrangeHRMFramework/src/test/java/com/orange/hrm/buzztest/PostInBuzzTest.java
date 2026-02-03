package com.orange.hrm.buzztest;

import org.testng.annotations.Test;

import com.orange.hrm.baseTest.BaseClass;
import com.orange.hrm.objectrepositoryutility.BuzzPage;
import com.orange.hrm.objectrepositoryutility.DashboardPage;

public class PostInBuzzTest extends BaseClass {

	@Test(groups = "regressionTest")
	public void postInBuzzTest() throws Throwable {

		// Click on Buzz Link
		DashboardPage dp = new DashboardPage(driver);
		dp.getBuzz().click();

		// Read test script data from excel file
		String post = eLib.getDataFromExcel("buzz", 1, 2);

		// Post something in the feed and verify that it is posted
		BuzzPage bp = new BuzzPage(driver);
		bp.postInBuzz(post);
		
	}

}
