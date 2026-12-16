package pagesobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrangeHRMSDashboardPage extends BasePage {
	
	WebDriver driver;
	
	public OrangeHRMSDashboardPage(WebDriver driver) {
		this.driver = driver;
	}
	
	WebElement dahsboardLabel = driver.findElement(By.xpath("//h6[text() = 'Dashboard'"));
	
	public boolean isDashboardDisplayed() {
		return isElementDisplayed(dahsboardLabel);
	}
	

}
