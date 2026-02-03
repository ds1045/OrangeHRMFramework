package com.orange.hrm.recruitmenttest;

import org.testng.annotations.Test;

import com.orange.hrm.baseTest.BaseClass;
import com.orange.hrm.objectrepositoryutility.AddCandidatePage;
import com.orange.hrm.objectrepositoryutility.AddVacancyPage;
import com.orange.hrm.objectrepositoryutility.DashboardPage;
import com.orange.hrm.objectrepositoryutility.RecruitmentPage;

public class AddInRecruitmentTest extends BaseClass {

	@Test(groups = "smokeTest")
	public void addCandidateInRecruitmentTest() throws Throwable {
	
		// Click on Recruitment Link
		DashboardPage dp = new DashboardPage(driver);
		dp.getRecuritment().click();
		RecruitmentPage rp = new RecruitmentPage(driver);
		rp.getCandidatesLink().click();
		rp.getAddBtn().click();
		
		// Read test script data from excel file
		String fn = eLib.getDataFromExcel("recruitment", 1, 2);
		String ln = eLib.getDataFromExcel("recruitment", 1, 3);
		String email = eLib.getDataFromExcel("recruitment", 1, 4);		
		
		// Enter first name, last name, vacancy, email
		AddCandidatePage acp = new AddCandidatePage(driver);
		acp.addCandidateName(fn, ln, email);
		
		// Verify whether the employee is added
		rp.verifyCandidateName(ln);
		
	}
	
	@Test(groups = "regressionTest")
	public void addVacancyInRecruitmentTest() throws Throwable {
		
		// Click on Recruitment Link
		DashboardPage dp = new DashboardPage(driver);
		dp.getRecuritment().click();
		RecruitmentPage rp = new RecruitmentPage(driver);
		rp.getVacanciesLink().click();
		rp.getAddBtn().click();
		
		// Read test script data from excel file
		String vacanyName = eLib.getDataFromExcel("recruitment", 4, 2);
		String hiringManager = eLib.getDataFromExcel("recruitment", 4, 3);
		String noOfPositions = eLib.getDataFromExcel("recruitment", 4, 4);

		// Enter vacancy name, job title, hiring manager, number of positions
		AddVacancyPage avp = new AddVacancyPage(driver);
		avp.addVacancy(vacanyName, hiringManager, noOfPositions);
		
		// Verify whether the vacancy is added
		rp.verifyVacancy();		
		
	}
}
