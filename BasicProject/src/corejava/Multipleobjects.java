package corejava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Multipleobjects {

	public  void  method1()
	{
		
		System.out.println("wikki");
	}
	
	public  void  method2()
	{
		
		System.out.println("wikki");
	}
	
	
	
	
	
	
	
	public static void main(String[] args) {
		Multipleobjects m = new Multipleobjects();
		Multipleobjects m1 = new Multipleobjects();
		m.method1();
		m1.method2();
	//	Methodsjava j = new Methodsjava();
    
		Methodsjava.getname("rags", "Thara");
		
		
		//System.out.println();
		
	}
}
