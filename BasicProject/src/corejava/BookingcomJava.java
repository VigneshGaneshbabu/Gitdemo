package corejava;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class BookingcomJava {
	
	  public static void main(String[] args) throws InterruptedException {
		 WebDriver driver = new ChromeDriver();
			driver.get("https://www.booking.com/");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//String name=method(driver);
		//	driver.findElement(By.xpath("//*[@aria-label ='Dismiss sign-in info.']")).click();	
		Thread.sleep(2000);	
		driver.findElement(By.xpath("//a[@data-testid='header-sign-in-button']")).click();
		String name=method(driver);
			driver.findElement(By.xpath("//input[@type='email']")).sendKeys(name);
				
	
	
	  }
	  
	  public static String method(WebDriver driver) throws InterruptedException {
		// WebDriver driver = new ChromeDriver();
		  driver.get("https://www.booking.com/");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
             driver.findElement(By.xpath("//*[@aria-label='Sign in']")).click();
             Thread.sleep(5000);
             //driver.findElement(By.xpath("//*[@aria-label ='Dismiss sign-in info.']")).click();
	String s=driver.findElement(By.xpath("//span[text()='You can sign in using your Booking.com account to access our services.']")).getText();
           
	
	String[] s1 =s.split("to");
	String[] s2=s1[0].split("your");
	String uname =s2[0];
	return uname;
	
	//String s3=s2[1];
	//return s3;


	           //0th index
	//1st in
	              
	  //      String[] s2=s1[0].split("your");
	        		//.split("your");
	    //   String uname =s2[1];
	      // System.out.println(uname);
	  
	  
	  
	  }
	}
	
		
		
		
			