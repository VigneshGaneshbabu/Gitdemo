package corejava;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Childwindows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector(".blinkingText")).click();
		
	
		 Set<String> windows=driver.getWindowHandles();//This methods returns all the ids of the opened windows
		 Iterator<String> it =windows.iterator();
		 String parentid= it.next();
		 String childid= it.next();
		 
		 driver.switchTo().window(childid);
		 //System.out.println(driver.findElement(By.xpath("//p[@class=im-para red]")).getText());
	
		System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText());

	
	
	
		String emailId= driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim().split(" ")[0];

		driver.switchTo().window(parentid);

		driver.findElement(By.id("username")).sendKeys(emailId);


	}
	
	
	

}
