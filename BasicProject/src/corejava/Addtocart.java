package corejava;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Addtocart {
	
	public static void main(String[] args) {
		
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	driver.manage().window().maximize();
	
	//Goal is to add items to the cart*********
	
	//Extract the addcartbutton webelement to click an item
	List <WebElement> products=driver.findElements(By.cssSelector("h4.product-name"));
	//System.out.println(products.get(0).getText());
	//It will print 1st item in the product 
	//If we need second item change the index
	//Lets See now,
	
	//System.out.println(products.get(10).getText());
	//But it is not a good practice, becuase the code is getting repeated so we have to use loop statement
	
	//so now
for (int i = 0; i <products.size(); i++) {
	
	//System.out.println(products.get(i).getText());
	
	String name=products.get(i).getText();
//we achieved***********kudos

//Now our goal is to add one product to the cart
	
	
	if (name.contains("Brocolli")) 
	{
		driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
		break;
		
	}
	
	
}
}

}




	

