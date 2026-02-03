package testcases_hardcoding;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;


public class AddEmployeeInPIMTest {

	public static void main(String[] args) throws AWTException {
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

		// Click on PIM link
		driver.findElement(By.linkText("PIM")).click();

		// Click on Add button
		driver.findElement(By.xpath("//button[contains(.,'Add')]")).click();

		// Enter First Name, Last Name, and Employee ID
		driver.findElement(By.name("firstName")).sendKeys("Divyanshu");
		driver.findElement(By.name("lastName")).sendKeys("Saxena");
		WebElement empID = driver.findElement(By.xpath("//div[.='Employee Id']//input"));
		empID.clear();
		empID.sendKeys("123");

		// Click on save button
		driver.findElement(By.cssSelector("[type='submit']")).click();

		// Capture the success message
		String msg = driver.findElement(By.cssSelector(".oxd-toast-content--success")).getText();
		System.out.println(msg);

		// Click on PIM link
		driver.findElement(By.linkText("PIM")).click();
		
		Robot robot = new Robot();
		// Enter Employee Name
		driver.findElement(By.xpath("//div[.='Employee Name']//input")).sendKeys("Divyanshu");
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		
		// Click on Search button
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		// Verify whether the employee is added
		String records = driver.findElement(By.xpath("//span[contains(.,'Record Found')]")).getText();
		if (records.contains("1")) {
			System.out.println("Employee added successfully in PIM");
		} else {
			System.out.println("Employee not added in PIM");
		}
		
		// Logout of the application
		driver.findElement(By.cssSelector(".oxd-userdropdown-tab")).click();
		driver.findElement(By.linkText("Logout")).click();

		driver.quit();

	}

}
