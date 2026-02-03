package testcases_hardcoding;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class PostInBuzzTest {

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

		// Click on Buzz Link
		driver.findElement(By.linkText("Buzz")).click();

		// Enter data in What's on your mind?
		driver.findElement(By.cssSelector("[placeholder='What's on your mind?']")).sendKeys("Hello World!");

		// Click on Post button
		driver.findElement(By.cssSelector("[type='submit']")).click();

		// Capture the success message
		String msg = driver.findElement(By.cssSelector(".oxd-toast-content--success")).getText();
		System.out.println(msg);

		// Click on Buzz Link
		driver.findElement(By.linkText("Buzz")).click();

		// Verify whether post is posted in Recent post
		String post = driver.findElement(By.cssSelector(".orangehrm-buzz-post-body")).getText();
		if (post.contains("Hello World!")) {
			System.out.println("Post posted successfully in Recent Post");
		} else {
			System.out.println("Post not posted in Recent Post");
		}

		// Logout of the application
		driver.findElement(By.cssSelector(".oxd-userdropdown-tab")).click();
		driver.findElement(By.linkText("Logout")).click();

		driver.quit();
	}

}
