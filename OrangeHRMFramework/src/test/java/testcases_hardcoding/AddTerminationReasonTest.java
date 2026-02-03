package testcases_hardcoding;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class AddTerminationReasonTest {

	public static void main(String[] args) {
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

		// Click on PIM Link
		driver.findElement(By.linkText("PIM")).click();

		// Click on Configuration dropdown
		driver.findElement(By.xpath("//span[contains(.,'Configuration')]/i")).click();

		// Select Termination Reasons Link
		driver.findElement(By.linkText("Termination Reasons")).click();

		// Click on Add button
		driver.findElement(By.xpath("//button[contains(.,'Add')]")).click();

		// Enter a reason in Name text field
		driver.findElement(By.xpath("//div[.='Name']//input")).sendKeys("Abscond");

		// Click on Save button
		driver.findElement(By.cssSelector("[type='submit']")).click();

		// Verify whether the reason is added to Termination Reasons
		List<WebElement> reasons = driver.findElements(By.cssSelector(".oxd-table-card"));
		for (WebElement webElement : reasons) {
			String reason = webElement.getText();
			if (reason.contains("Abscond")) {
				System.out.println("Termination Reason added successfully");
			}
		}

		// Logout of the application
		driver.findElement(By.cssSelector(".oxd-userdropdown-tab")).click();
		driver.findElement(By.linkText("Logout")).click();

		driver.quit();
	}

}
