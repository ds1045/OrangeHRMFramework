package testcases_hardcoding;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AddEmployeeInPIM_AssignUserRoleInAdminTest {

	public static void main(String[] args) throws AWTException, InterruptedException {
		// TODO Auto-generated method stub

		// Avoid Change Password popup
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);

		// Launch Empty browser and implicit wait for 15 seconds
		WebDriver driver = new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		// Navigate to OrangeHRM
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		// Login with valid credentials
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector("[type='submit']")).click();

		// Click on PIM link
		driver.findElement(By.linkText("PIM")).click();

		// Click on Add button
		driver.findElement(By.xpath("//button[contains(.,'Add')]")).click();

		// Enter first name, last name and employee ID
		driver.findElement(By.name("firstName")).sendKeys("Test");
		driver.findElement(By.name("lastName")).sendKeys("practice");
		driver.findElement(By.xpath("//div[.='Employee Id']//input")).sendKeys("123");

		// Click on Save button
		driver.findElement(By.xpath("//button[contains(.,'Save')]")).click();

		// Capture the success message
		String msg = driver.findElement(By.cssSelector(".oxd-toast-content--success")).getText();
		System.out.println("Employee Status in PIM module --> "+msg);

		// Click on Admin link
		driver.findElement(By.linkText("Admin")).click();

		// Click on Add button
		driver.findElement(By.xpath("//button[contains(.,'Add')]")).click();

		Robot robot = new Robot();
		// Enter user role, employee name, status, username, password, confirm password
		driver.findElement(By.xpath("//div[.='User Role']/..//div[@tabindex='0']")).click();
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		driver.findElement(By.xpath("//div[.='Employee Name']//input")).sendKeys("Test practice");
		Thread.sleep(3000);
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		driver.findElement(By.xpath("//div[.='Status']/..//div[@tabindex='0']")).click();
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		driver.findElement(By.xpath("//div[.='Username']//input")).sendKeys("test123");
		driver.findElement(By.xpath("//div[.='Password']//input")).sendKeys("Test123456");
		driver.findElement(By.xpath("//div[.='Confirm Password']//input")).sendKeys("Test123456");

		// Click on Save button
		driver.findElement(By.xpath("//button[contains(.,'Save')]")).click();

		// Capture the success message
		String msg2 = driver.findElement(By.cssSelector(".oxd-toast-content--success")).getText();
		System.out.println("Employee Status in Admin module --> "+msg2);

		// Click on Admin link
		driver.findElement(By.linkText("Admin")).click();
		
		// Enter username in search text field 
		driver.findElement(By.xpath("//div[.='Username']//input")).sendKeys("test123");
		
		// Click on Search button
		driver.findElement(By.xpath("//button[contains(.,'Search')]")).click();
		
		// Verify the test case
		String records = driver.findElement(By.xpath("//span[contains(.,'Records Found')]")).getText();
		if(records.contains("1")) {
			System.out.println("Employee with User Role created successfully");
		} else {
			System.out.println("Employee not created");
		}

		// Logout of the application
		driver.findElement(By.cssSelector(".oxd-userdropdown-tab")).click();
		driver.findElement(By.linkText("Logout")).click();
		
		driver.quit();
	}

}
