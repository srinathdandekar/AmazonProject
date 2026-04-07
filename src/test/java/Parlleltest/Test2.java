package Parlleltest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.Test;

public class Test2 {
	WebDriver driver;
	@Test
	public void Browserlauch() {
		System.out.println("Chrome");
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	}
	
	
	@Test
	public void test() {
		System.out.println("safari");
		driver = new SafariDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

	}
}
