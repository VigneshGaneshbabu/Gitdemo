package corejava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Isenabled {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();	
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@name='ctl00$mainContent$view_date2']")).isEnabled();
		driver.findElement(By.xpath("//input[@name='ctl00$mainContent$view_date2']")).click();
		
		driver.findElement(By.xpath("//input[@name='ctl00$mainContent$view_date2']")).isEnabled();
		
		System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
		
		if (driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1"))
			
		{
			
			System.out.println("its enabled");
			Assert.assertTrue((driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1")));
			
			
		}
		
		else {
			System.out.println("not enabled");
		}
		
	}

}
