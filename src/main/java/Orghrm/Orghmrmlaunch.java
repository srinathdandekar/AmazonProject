package Orghrm;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Orghmrmlaunch {

	WebDriver driver;
	WebDriverWait wait;

	// Constructor
	public Orghmrmlaunch(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // 10 sec wait
	}

	// Locator
	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement emailbox;

	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement passwordbox;

	@FindBy(xpath = "//button[normalize-space()='Login']")
	WebElement button;

	// Action method with wait
	public void enterUsername(String username) {
		wait.until(ExpectedConditions.visibilityOf(emailbox));
		emailbox.sendKeys(username);
	}

	public void enterPassword(String password) {
		wait.until(ExpectedConditions.visibilityOf(passwordbox));
		passwordbox.sendKeys(password);
	}

	public void login() {
		wait.until(ExpectedConditions.visibilityOf(button));

		button.click();

	}
}