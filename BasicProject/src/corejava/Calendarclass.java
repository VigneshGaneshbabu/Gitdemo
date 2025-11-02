package corejava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Calendarclass {
	
	
	
	
	
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();	
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
System.out.println((driver.findElement(By.xpath(("(//button[@class='ui-datepicker-trigger'])[1]"))).isSelected()));
	driver.findElement(By.xpath(("(//button[@class='ui-datepicker-trigger'])[1]"))).click();
	Assert.assertFalse(driver.findElement(By.xpath(("(//button[@class='ui-datepicker-trigger'])[1]"))).isSelected());
		//System.out.println(driver.findElement(By.xpath(("(//button[@class='ui-datepicker-trigger'])[1]"))).isSelected());
		Thread.sleep(3000);
		
	driver.findElement(By.xpath("//a[@class='ui-state-default ui-state-highlight ui-state-active ui-state-hover']")).click();
	//Thread.sleep(3000);
//System.out.println((driver.findElement(By.xpath("//a[@class='ui-state-default ui-state-highlight ui-state-active ui-state-hover']"))).isSelected());
	
	}
	
	

}
