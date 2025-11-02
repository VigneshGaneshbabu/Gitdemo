package corejava;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Extractingstring {
	
	WebDriver w ;

	
	public static void main(String[] args) throws InterruptedException, IOException {
		
	    WebDriver driver = new ChromeDriver();
	 String password =getpwd(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//String password =getpwd(driver);
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().window().maximize();
		//getpwd(driver);
		
		driver.findElement(By.id("inputUsername")).sendKeys("wikki");
		driver.findElement(By.name("inputPassword")).sendKeys(password);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		//driver.findElement(By.linkText("Forgot your password?")).click();
		//Thread.sleep(3000);
		//driver.findElement(By.xpath("//button[@class='reset-pwd-btn']")).click();
	
	//System.out.println(driver.findElement(By.xpath("//p[@class='infoMsg']")).getText());
	
	}
             
	 //File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	 
	public static String getpwd(WebDriver driver ) throws InterruptedException, IOException 
	{
		File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File ("C:\\Users\\Admin\\Desktop\\ScreenShots"));
 		
		
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@class='reset-pwd-btn']")).click();	
   String s=driver.findElement(By.xpath("//p[@class='infoMsg']")).getText();
           String [] s1=s.split("'");
             String[] s2=s1[1].split("'");
             return s2[0];

     //	File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		//FileUtils.copyFile(src, new File ("C:\\Users\\Admin\\Desktop\\ScreenShots"));
     		
             
}

}
