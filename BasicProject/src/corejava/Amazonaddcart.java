package corejava;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazonaddcart {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.ca/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.findElement(By.id("sp-cc-accept")).click();
		//Thread.sleep(5000);
		driver.findElement(By.id("nav-search-bar-form")).click();
driver.findElement(By.id("twotabsearchtextbox")).sendKeys("samsung phone");
		//driver.findElement(By.xpath("//[@for='twotabsearchtextbox']/following-sibling::input")).sendKeys("samsung phone");
		
driver.findElement(By.id("nav-search-submit-button")).click();	
//driver.findElement(By.id("//span[@id='a-autoid-9']")).click();
//List<WebElement> products =driver.findElements(By.cssSelector(".puis-atcb-container"));	
  //       System.out.println(products.get(0).getText());
	}

}
