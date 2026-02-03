package testcases_hardcoding;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class AddEmployeeInAdminTest {

	public static void main(String[] args) throws AWTException, InterruptedException {
		// TODO Auto-generated method stub

		// Launch Empty WebBrowser and maximize the browser window
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); // Navigate to OrangeHRM

		// Login with valid credentials (UN & PWD)
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector("[type='submit']")).click();

		// Click on Admin link
		driver.findElement(By.linkText("Admin")).click();

		// Click on Add button
		driver.findElement(By.xpath("//button[contains(.,'Add')]")).click();

		Robot robot = new Robot();
		// Enter User Role, Employee Name, Status, Username, Password and Confirm Password
		driver.findElement(By.xpath("//div[.='User Role']/..//div[@tabindex='0']")).click();
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		driver.findElement(By.xpath("//div[.='Employee Name']//input")).sendKeys("A");
		Thread.sleep(2000);
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		driver.findElement(By.xpath("//div[.='Status']/..//div[@tabindex='0']")).click();
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		driver.findElement(By.xpath("//div[.='Username']//input")).sendKeys("divyanshu2020");
		driver.findElement(By.xpath("//div[.='Password']//input")).sendKeys("d123456");
		driver.findElement(By.xpath("//div[.='Confirm Password']//input")).sendKeys("d123456");
		
		// Click on save button
		driver.findElement(By.cssSelector("[type='submit']")).click();

		// Click on Admin Link
		driver.findElement(By.linkText("Admin")).click();

		// Enter Username, User Role, Employee Name, and Status
		driver.findElement(By.xpath("//div[.='Username']//input")).sendKeys("divyanshu2020");
		driver.findElement(By.xpath("//div[.='User Role']/..//div[@tabindex='0']")).click();
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		driver.findElement(By.xpath("//div[.='Employee Name']//input")).sendKeys("A");
		Thread.sleep(2000);
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		driver.findElement(By.xpath("//div[.='Status']/..//div[@tabindex='0']")).click();
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		// Click on Search button
		driver.findElement(By.cssSelector("[type='submit']")).click();

		// Verify whether the employee is added from the records found section
		String records = driver.findElement(By.xpath("//span[contains(.,'Record Found')]")).getText();
		if (records.contains("1")) {
			System.out.println("Employee added successfully in Admin");
		} else {
			System.out.println("Employee not added in Admin");
		}

		// Logout of the application
		driver.findElement(By.cssSelector(".oxd-userdropdown-tab")).click();
		driver.findElement(By.linkText("Logout")).click();

		driver.quit();

	}

}
