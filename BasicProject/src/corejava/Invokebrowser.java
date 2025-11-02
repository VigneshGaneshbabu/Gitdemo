package corejava;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;

public class Invokebrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//For me,
// Chromedriver is to talk to the Chromebrowser
		//Chromedriver have methods to automate in chromebrowser
		//Firefoxdriver have methods to automate Firefoxbrowser
		//Webdriver interface will have all the browser common methods+ 
		//Class specific methods
		
		
		//ChromeDriver driver = new ChromeDriver();
		//FirefoxDriver driver = new FirefoxDriver();
		//WebDriver driver = new ChromeDriver();
		//WebDriver driver = new FirefoxDriver();
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://www.booking.com/index.en-gb.html?aid=2369666&pagename=en-ca-booking-desktop&label=msn-yGWMxIxUGHRx2hxaGB_grw-80608133315410:tikwd-80608309738956:loc-32:neo:mte:lp118250:dec:qshotels%20booking%20online&utm_campaign=English_Canada%20EN%20CA&utm_medium=cpc&utm_source=bing&utm_term=yGWMxIxUGHRx2hxaGB_"
				+ "grw&msclkid=95ed44d39925135f3dc72c9d9e74a205&utm_content=Booking%20-%20Desktop");
		
		
		System.out.println(driver.getTitle());
		driver.close();
	}

}
