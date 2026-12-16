package login;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pagesobjects.OrangeHRMSDashboardPage;
import pagesobjects.OrangeHRMSLoginPage;
import reporter.BaseTest;

public class DashboardTest extends BaseTest{
	
	@Test
	public void testDashboard() {
		
		WebDriver driver = initializeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		OrangeHRMSLoginPage loginPage = new OrangeHRMSLoginPage(driver);
		loginPage.enterUsername("Admin");
		loginPage.enterPassword("admin123");
		loginPage.clickOnLoginButton();
		
		OrangeHRMSDashboardPage dashboardPage = new OrangeHRMSDashboardPage(driver);
		
		Assert.assertTrue(dashboardPage.isDashboardDisplayed());
		
	}

}
