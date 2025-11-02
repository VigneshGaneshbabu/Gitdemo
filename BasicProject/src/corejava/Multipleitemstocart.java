package corejava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Multipleitemstocart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.manage().window().maximize();
		
		//Creating an Array to add multiple items
		//what are the items?? Here it is!
		
		//dataype refname = dataype[no.of values]		
				String[] itemsneeded=new String[3];		
				itemsneeded[0]="Brocolli";
				itemsneeded[1]="Cauliflower";
			    itemsneeded[2]="Cucumber";
				
		List <WebElement> products=driver.findElements(By.cssSelector("h4.product-name"));
		
		for (int i = 0; i <products.size(); i++) 
		{
			
			int j =0;
			String name=products.get(i).getText();
			String[] list=name.split("-");
			String formatedlist =list[0].trim();
		
		
			//Converting array to arraylist
			List<String> Needtoadd =Arrays.asList(itemsneeded);
			
			if (Needtoadd.contains(formatedlist)) 
			{
				
				j++;
				driver.findElements(By.cssSelector("div.product-action")).get(i).click();
				
				if (j==3) 
				
				{
					break;
				}
				
				
				
				
		}

		
		
		}	

}
}

