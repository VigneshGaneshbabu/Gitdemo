package testreports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BasicReportClass {
	
	ExtentReports extent;
	@BeforeTest
public void config() {
	
		String path = System.getProperty("user.dir")+"\\ExtentRepots\\index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("web results");
		reporter.config().setDocumentTitle("test results");
		
		
		extent =new ExtentReports();
		extent.attachReporter(reporter);
		
		
}



@Test
public void demotest() 
      {
	extent.createTest("demotest");
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.udemy.com/");
	driver.close();
	extent.flush();
	
	}


}
