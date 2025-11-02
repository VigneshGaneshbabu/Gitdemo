package corejava;

import java.util.List;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuugestivedrop {
	public static void main(String[] args) throws InterruptedException {

		// TODO Auto-generated method stub



	//	System.setProperty("webdriver.chrome.driver", "C://chromedriver.exe");

		WebDriver driver =new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

		driver.findElement(By.id("autosuggest")).sendKeys("Ma");

		Thread.sleep(3000);

		List<WebElement> options =driver.findElements(By.cssSelector("ul[class='ui-autocomplete ui-front ui-menu ui-widget ui-widget-content ui-corner-all'] a"));
     //  System.out.println(options.getFirst());
		
		
		 
		for(WebElement option :options)

		{

		if(option.getText().equalsIgnoreCase("Christmas Island"))

		{

			option.click();

		break;

	//Assert.assertEquals(("option", "Christmas Island"));

		}

		}

















		}



		}