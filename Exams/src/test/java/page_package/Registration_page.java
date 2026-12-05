package page_package;

import java.io.File;
import java.time.Duration;
import java.util.logging.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import org.testng.Assert;

public class Registration_page {
WebDriver driver;

@FindBy(xpath="//*[@id=\"firstName\"]")WebElement  firstname;
@FindBy(xpath="//*[@id=\"lastName\"]")WebElement lastname;
@FindBy(xpath="//*[@id=\"userEmail\"]")WebElement gmail;
@FindBy(xpath="/html/body/div/div/div/div/div[2]/div[1]/form/div[4]/div[2]/input")WebElement phno;
@FindBy(xpath="/html/body/div/div/div/div/div[2]/div[1]/form/div[3]/div[2]/div[1]/input")WebElement gender;
@FindBy(xpath="/html/body/div/div/div/div/div[2]/div[1]/form/div[6]/div[2]/div/div/div[1]/div[2]")WebElement subject;
@FindBy(xpath="/html/body/div/div/div/div/div[2]/div[1]/form/div[7]/div[2]/div[1]/input")WebElement hoby ;
@FindBy(xpath="/html/body/div/div/div/div/div[2]/div[1]/form/div[8]/div[2]/input")WebElement  upload;
@FindBy(xpath="/html/body/div/div/div/div/div[2]/div[1]/form/div[9]/div[2]/textarea")WebElement address;


public Registration_page(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}

public void titleverify() {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	System.out.println(driver.getTitle());
	String expect="demosite";
	String actual=driver.getTitle();
	Assert.assertEquals(expect,actual);
	System.out.println("verifyed page title Successfully");
	}
public void detailsfill() {
	firstname.sendKeys("Sherin");
	lastname.sendKeys("Raj");
	gmail.sendKeys("1234@gmail.com");
	gender.click();
	phno.sendKeys("96565422112");
	//subject.sendKeys("Maths");
	hoby.click();
//	upload.click();
//	upload.sendKeys("./Exams/image/face.png");
	address.sendKeys("kannur,kerala");
//	Select sel=new Select;
	
//File sc=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//FileHandler.copy(sc,new File("./screensht/st.png"));

}

}
