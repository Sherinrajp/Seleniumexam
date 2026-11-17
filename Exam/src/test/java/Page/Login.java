package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;



public class Login {
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
@Test
public void loginpage() {
	WebElement user=driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input"));
	user.click();
	user.sendKeys("Admin");
	WebElement pass=driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input"));
	pass.sendKeys("admin123");
	WebElement loginbt=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
	loginbt.click();
}
}
