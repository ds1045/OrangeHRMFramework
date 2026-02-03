package testcases_hardcoding;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class AddCandidatesInRecruitmentTest {

	public static void main(String[] args) throws InterruptedException, AWTException {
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

		// Click on Recruitment Link
		driver.findElement(By.linkText("Recruitment")).click();

		// Click on Vacancies Link
		driver.findElement(By.linkText("Candidates")).click();

		// Click on Add button
		driver.findElement(By.xpath("//button[contains(.,'Add')]")).click();

		Robot robot = new Robot();
		// Enter first name, last name, vacancy, email
		driver.findElement(By.name("firstName")).sendKeys("Pavan");
		driver.findElement(By.name("lastName")).sendKeys("Vasudev");
		driver.findElement(By.xpath("//div[.='Vacancy']/..//div[@tabindex='0']")).click();
		Thread.sleep(2000);
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		driver.findElement(By.xpath("//div[.='Email']/..//input")).sendKeys("vasudevpavan@gmail.com");

		// Click on save button
		driver.findElement(By.cssSelector("[type='submit']")).click();

		// Click on Recruitment Link
		Thread.sleep(3000);
		driver.findElement(By.linkText("Dashboard")).click();
		Thread.sleep(1000);
		driver.findElement(By.linkText("Recruitment")).click();

		// Click on Vacancies Link
		driver.findElement(By.linkText("Candidates")).click();

		// Enter Candidate Name
		driver.findElement(By.xpath("//div[.='Candidate Name']//input")).sendKeys("Pavan");
		Thread.sleep(2000);
		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		driver.findElement(By.cssSelector("[type='submit']")).click();

		// Verify whether the employee is added
		String records = driver.findElement(By.xpath("//span[contains(.,'Record Found')]")).getText();
		if (records.contains("1")) {
			System.out.println("Candidate added successfully");
		} else {
			System.out.println("Candidate not added");
		}

		// Logout of the application
		driver.findElement(By.cssSelector(".oxd-userdropdown-tab")).click();
		driver.findElement(By.linkText("Logout")).click();

		driver.quit();
	}

}
