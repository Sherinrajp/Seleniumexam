package base;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class base1 {
ChromeDriver driver;
@BeforeMethod
public void open() {
	driver=new ChromeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().window().maximize();
}

public void object() {
	S
}

@AfterMethod
public void close() {
	driver.quit();
}
}
