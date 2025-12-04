package Testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.LoginPage;

public class s4_loginPage_Test {
	WebDriver driver;
	LoginPage loginPage;

	@BeforeClass
	public void setUp() {
		// Set the path for chromedriver (update as needed)
		By Advanced = By.xpath("//button[@id=\"details-button\"]");
		By Proceed = By.xpath("//a[@id=\"proceed-link\"]");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://s4.inhouse.net/");
		driver.findElement(Advanced).click();
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(Proceed).click();
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		loginPage = new LoginPage(driver);

	}

	@Test(priority = 1)
	public void validLoginTest1() {
		// Use invalid credentials
		loginPage.setValidEmail("anu.ms");
		WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(30));
		loginPage.setValidPassword("P00rnam@123#");
		WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(20));
		loginPage.clickSignIn();
		WebDriverWait wait5 = new WebDriverWait(driver, Duration.ofSeconds(20));
		Assert.assertTrue(driver.getCurrentUrl().contains("index"),
				"User couldn't able to login with valid credentials.");
	}
}
