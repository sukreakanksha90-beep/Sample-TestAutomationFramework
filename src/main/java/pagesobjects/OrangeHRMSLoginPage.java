package pagesobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrangeHRMSLoginPage extends BasePage {
	
	WebDriver driver;
	
	public OrangeHRMSLoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void enterUsername(String username) {
		
		setText(driver.findElement(By.xpath("//input[@name='username']")), username);
	}
	
	public void enterPassword(String password) {
		setText(driver.findElement(By.xpath("//input[@name='password']")), password);
	}
	
	public void clickOnLoginButton() {
		//driver.findElement(By.xpath("//button[@type='submit']")).click();
		clickOnElement(driver.findElement(By.xpath("//button[@type='submit']")));
	}

}
