package testcases_hardcoding;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EditMyInfoDetailsTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		// Launch Empty WebBrowser and maximize the browser window
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); // Navigate to OrangeHRM

		// Login with valid credentials (UN & PWD)
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector("[type='submit']")).click();

		// Click on My Info Link
		driver.findElement(By.linkText("My Info")).click();

		// Edit First Name, Last Name and Employee ID
		WebElement firstName = driver.findElement(By.name("firstName"));
		Thread.sleep(1000);
		firstName.sendKeys(Keys.CONTROL + "a");
		firstName.sendKeys(Keys.BACK_SPACE);
		Thread.sleep(1000);
		firstName.sendKeys("Reshab");
		WebElement lastName = driver.findElement(By.name("lastName"));
		Thread.sleep(1000);
		lastName.sendKeys(Keys.CONTROL + "a");
		lastName.sendKeys(Keys.BACK_SPACE);
		Thread.sleep(1000);
		lastName.sendKeys("Patel");
		WebElement empId = driver.findElement(By.xpath("//div[.='Employee Id']//input"));
		Thread.sleep(1000);
		empId.sendKeys(Keys.CONTROL + "a");
		empId.sendKeys(Keys.BACK_SPACE);
		Thread.sleep(1000);
		empId.sendKeys("876543210");

		// Click on Save button
		driver.findElement(By.cssSelector("[type='submit']")).click();

		// Logout of the application
		driver.findElement(By.cssSelector(".oxd-userdropdown-tab")).click();
		driver.findElement(By.linkText("Logout")).click();

		// Login with valid credentials (UN & PWD) again
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector("[type='submit']")).click();

		// Click on My Info Link
		driver.findElement(By.linkText("My Info")).click();
		Thread.sleep(2000);

		// Verify that edited details are updated
		@Nullable
		String firstname = driver.findElement(By.name("firstName")).getAttribute("value");
		@Nullable
		String lastname = driver.findElement(By.name("lastName")).getAttribute("value");
		@Nullable
		String empid = driver.findElement(By.xpath("//div[.='Employee Id']//input")).getAttribute("value");
		System.out.println(firstname);
		System.out.println(lastname);
		System.out.println(empid);
		if (firstname.contains("Reshab") && lastname.contains("Patel") && empid.contains("876543210")) {
			System.out.println("Details edited successfully");
		} else {
			System.out.println("Details not edited");
		}

		// Logout of the application
		driver.findElement(By.cssSelector(".oxd-userdropdown-tab")).click();
		driver.findElement(By.linkText("Logout")).click();

		driver.quit();
	}

}
