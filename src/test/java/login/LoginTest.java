package login;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import org.testng.asserts.SoftAssert;
import pagesobjects.LinkedSignInPage;
import reporter.BaseTest;

public class LoginTest extends BaseTest {

	@Test
	public void testLoginpage() {
		WebDriver driver = initializeDriver();
		driver.get("https://www.linkedin.com/login");
		
		LinkedSignInPage linkedSignInPage = new LinkedSignInPage(driver);
		Assert.assertTrue(linkedSignInPage.isLoginPageDisplayed());
	}
	
	@Test
	public void testValidLogin() {
		
		WebDriver driver = initializeDriver();
		driver.get("https://www.linkedin.com/login");
		
		LinkedSignInPage linkedSignInPage = new LinkedSignInPage(driver);
		linkedSignInPage.enterEmail("vishal.sudrik555@gmail.com");
		linkedSignInPage.enterPassword("Test@12345");
	}

	@Test
	public void testLoginpageWithSoftAssertions() {
		WebDriver driver = initializeDriver();
		driver.get("https://www.linkedin.com/login");

		LinkedSignInPage linkedSignInPage = new LinkedSignInPage(driver);

		SoftAssert softAssert = new SoftAssert();

		System.out.println("Validating email text field on sign in page");
		softAssert.assertTrue(linkedSignInPage.isEmailFieldDisplayed());

		System.out.println("Validating password text field on sign in page");
		softAssert.assertTrue(linkedSignInPage.isPasswordFieldDisplayed());

		System.out.println("Validating sign in page");
		softAssert.assertTrue(linkedSignInPage.isLoginPageDisplayed());

		softAssert.assertAll();

	}
}
