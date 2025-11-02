package Test;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class day1 {
	
	@BeforeClass
	public void classlevel()
	{
	System.out.println("I am the queen");
	}
	
	
	@BeforeSuite
	public void suitelevel()
	{
	System.out.println("I am the king");
	} 
	
    @AfterSuite
	public void belowlevel()
	{
	System.out.println("I am the soldier");
	}
	
    @BeforeTest
	public void whichlang()
    {
  	  System.out.println("I speak french");
    }
	
	
	@BeforeMethod
	public void repeatmethod()
	{
	System.out.println("I execute before everymethod");
	}
	
	@Parameters({"URL"})
	@Test
	  public void Englishwords(String name)
	      {
	    System.out.println("Hello");
	    System.out.println(name);
	      }
	
	@Test(groups= {"smoke"},dependsOnMethods= {"Germanwords"})
	
	public  void Frenchwords()
	 {
  	  System.out.println("bonjour");
    }
	
	@AfterClass(groups= {"smoke"})
	  	  public void classlowlevel()
	  	  {
	  	  System.out.println("I am the lower level in the class");
	    }
	
	@AfterTest
	public void telme()
	{
		System.out.println("I speak engish too");
	}
	
	
	
	@Test(groups={"smoke"})
	public void Germanwords()
	 {
 	   System.out.println("gello");
   }
	
	
	
	

	}


