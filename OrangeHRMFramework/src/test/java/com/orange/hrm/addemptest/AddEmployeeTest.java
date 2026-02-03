package com.orange.hrm.addemptest;

import org.testng.annotations.Test;

import com.orange.hrm.baseTest.BaseClass;
import com.orange.hrm.objectrepositoryutility.AddEmployeePage;
import com.orange.hrm.objectrepositoryutility.AddUserPage;
import com.orange.hrm.objectrepositoryutility.AdminPage;
import com.orange.hrm.objectrepositoryutility.DashboardPage;
import com.orange.hrm.objectrepositoryutility.PIMPage;

public class AddEmployeeTest extends BaseClass {

	@Test(priority = 1, groups = {"smokeTest", "regressionTest"})
	public void addEmployeeeInPIMTest() throws Throwable {
		
		// Click on PIM Link and then click on Add button
		DashboardPage dp = new DashboardPage(driver);
		dp.getPIM().click();
		PIMPage pp = new PIMPage(driver);
		pp.getAddBtn().click();
		
		// Read test script data from excel files
		String fn = eLib.getDataFromExcel("addemp", 1, 2);
		String ln = eLib.getDataFromExcel("addemp", 1, 3);
		String un = eLib.getDataFromExcel("addemp", 1, 4);
		String pwd = eLib.getDataFromExcel("addemp", 1, 5);
		String cnfpwd = eLib.getDataFromExcel("addemp", 1, 6);

		// Add Employee
		AddEmployeePage ae = new AddEmployeePage(driver);
		ae.addEmployee(fn, ln, un, pwd, cnfpwd);
		
		// Verify that employee is added
		pp.searchEmp(fn+" "+ln);
		
	}
	
	 
	
	@Test(priority = 2, groups = "regressionTest")
	public void addEmployeeInPIMAssignedUserRoleInAdminTest() throws Throwable {
		
		// Click on PIM Link and then click on Add button
		DashboardPage dp = new DashboardPage(driver);
		dp.getPIM().click();
		PIMPage pp = new PIMPage(driver);
		pp.getAddBtn().click();
		
		// Read test script data from excel file
		String fn = eLib.getDataFromExcel("addemp", 7, 2);
		String ln = eLib.getDataFromExcel("addemp", 7, 3);
		String un = eLib.getDataFromExcel("addemp", 7, 4);
		String pwd = eLib.getDataFromExcel("addemp", 7, 5);
		String cnfpwd = eLib.getDataFromExcel("addemp", 7, 6);
		
		// Add Employee
		AddEmployeePage ae = new AddEmployeePage(driver);
		ae.addEmployee(fn, ln, un, pwd, cnfpwd);
		
		// Add User Role in Admin
		ae.getAdminLink().click();
		AdminPage ap = new AdminPage(driver);
		ap.getAddBtn().click();
		AddUserPage au = new AddUserPage(driver);
		au.addUser(fn+" "+ln, un, pwd, cnfpwd);		
		
		// Verify that employee is added  
		ap.searchEmpUserRole(un);
		
	}
	
	@Test(priority = 3, groups = "smokeTest")
	public void addEmployeeInAdminTest() throws Throwable {
		
		// Click on Admin Link and then click on Add button
		DashboardPage dp = new DashboardPage(driver);
		dp.getAdmin().click();
		AdminPage ap = new AdminPage(driver);
		ap.getAddBtn().click();
		
		// Read test script data from excel file
		String un = eLib.getDataFromExcel("addemp", 4, 2);
		String pwd = eLib.getDataFromExcel("addemp", 4, 3);
		String cnfpwd = eLib.getDataFromExcel("addemp", 4, 4);
		String empName = eLib.getDataFromExcel("addemp", 4, 5);
		
		// Add User
		AddUserPage au = new AddUserPage(driver);
		au.addUser(empName, un, pwd, cnfpwd);
		
		// Verify that employee is added
		ap.searchEmp(un, empName);
		
	}
	
}
