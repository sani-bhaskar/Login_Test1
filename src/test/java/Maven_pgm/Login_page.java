package Maven_pgm;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class Login_page {
	
	public WebDriver driver;
  @Test
  public void f() {
	  driver.get("https://demoqa.com/login");
	  driver.manage().window().maximize();
	  driver.findElement(By.xpath("//input[@type='text']")).sendKeys("ABCabc123!@#");
	  driver.findElement(By.xpath("//input[@type='password']")).sendKeys("ABCabc123!@#");
	  driver.findElement(By.xpath("//button[@id='login']")).click();
	  //Login Page of demoguru99.com/V4
	  
  }
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
  }

  @AfterTest
  public void afterTest() {
	  //driver.close();
  }

}
