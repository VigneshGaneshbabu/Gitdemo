package corejava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdownclass {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		//driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		//driver.manage().window().maximize();
		
		//ebElement Staticdrop =driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		
		//Select dropdown = new Select(Staticdrop);
		//dropdown.selectByIndex(2);
		//System.out.println(dropdown.getFirstSelectedOption().getText());
				
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//driver.findElement(By.id("divpaxinfo")).click();
		//Thread.sleep(2000);
		//driver.findElement(By.id("hrefIncAdt")).click();
		//Thread.sleep(2000);
		
		//int i =1;
		//while (i<=8) {
			//driver.findElement(By.id("hrefIncAdt")).click();
			//i++;
		
		
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXTaction")).click();
		driver.findElement(By.xpath("//a[@value='MAA']")).click();
		driver.findElement(By.xpath("(//a[@value='BLR'])[2]")).click()	;	}
	//driver.findElement(By.xpath("//a[@value='MAA']")).click();
		
		
		
		
		
		
	}
	

