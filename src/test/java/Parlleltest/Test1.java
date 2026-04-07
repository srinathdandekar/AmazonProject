package Parlleltest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.Test;

public class Test1 {

	WebDriver driver;
	@Test
	public void Browserlauch() {
		System.out.println("Chrome");
		driver = new ChromeDriver();
		driver.get("https://www.google.com");

	}
	
	
	@Test
	public void test() {
		System.out.println("safari");
		driver = new SafariDriver();
		driver.get("https://www.google.com");

	}
	
	
	
}
