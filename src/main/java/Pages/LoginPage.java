package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver; // must be an instance field

	private By emailField = By.xpath("//input[@type='text']");
	private By passwordField = By.xpath("//input[@type='password']");
	private By signInButton = By.xpath("//input[@type='submit']");

	public LoginPage(WebDriver driver) { // constructor
		this.driver = driver; // store driver here
	}

	public void setValidEmail(String email) {
		driver.findElement(emailField).sendKeys(email);
	}

	public void setValidPassword(String password) {
		driver.findElement(passwordField).sendKeys(password);
	}

	public void clickSignIn() {
		driver.findElement(signInButton).click();
	}
}
