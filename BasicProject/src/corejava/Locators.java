package corejava;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Locators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		//System.setProperty(, )

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("wikki");
		driver.findElement(By.name("inputPassword")).sendKeys("wikki");
		driver.findElement(By.className("submit")).click();
		//driver.findElement(By.id("visitUsTwo")).click();
          System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
          
          String s="rahulshettyacademy";
	//driver.findElement(By.xpath("//*[text()='Forgot your password?']")).click();
          driver.findElement(By.linkText("Forgot your password?")).click();
	
          
	}
	
	
	
	
	
	
	

}
