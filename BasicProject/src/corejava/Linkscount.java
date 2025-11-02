package corejava;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkscount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://qaclickacademy.com/practice.php");
		driver.manage().window().maximize();
		//To get the number of links present in the webpage
		System.out.println(driver.findElements(By.tagName("a")).size());	
		
		
		//To find the number of links present in the footer section
		
		//we have to limit the scope of the driver
		
		
		WebElement 	footer =driver.findElement(By.id("gf-BIG"));
		
		System.out.println(footer.findElements(By.tagName("a")).size());	
		
	//	WebElement colomn=footer.findElements("//td/ul");
		
		WebElement coloumndriver=footer.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		
		
		
	}
	}
