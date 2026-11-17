import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Orange {
ChromeDriver driver;
@BeforeTest
public void open() {
	driver=new ChromeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().window().maximize();
	
}

@Test
	public void page() {
WebElement user=driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input"));
user.click();
user.sendKeys("Admin");
WebElement pass=driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input"));
pass.sendKeys("admin123");
WebElement loginbt=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
loginbt.click();

//File sc=((TakesScreenshot)driver).getScreenshotas(OutputType:FILE);
//FileHandler copy(sc,new File("./screenshot/page.png"));
	}
}
