package base_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import page_package.Registration_page;

public class Base_cls {
public static WebDriver driver;
public Registration_page regobj;
@BeforeTest
public void open() {
	driver= new ChromeDriver();
	driver.get("https://demoqa.com/automation-practice-form");
	driver.manage().window().maximize();
}
@BeforeMethod
public void object() {
	regobj=new Registration_page(driver);
}
@AfterTest
public void close() {
	driver.quit();
}
}
