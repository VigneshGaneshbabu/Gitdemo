package corejava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Methodsjava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Methodsjava j = new Methodsjava();
		String t=j.getname("wikki","rags");
		System.out.println(t);
		//String s1 ="thara";
		//String s2 = "baby"+t;
		//System.out.println(s2);
	
		
		//ParameterJava p = new ParameterJava();
		//p.add("wikki", "rags");
		
		
		
	//	int y =save+5;
		//System.out.println(y)
		
		
		
		
	}

	
	//WHY METHODS?
	//ANS:-If we want to use a piece of code needs to be executed without writting it--
	//again and again we can wrap them inside a block by naming the code,that naming--
	//is method
	//imp:-Always methods should be outside the main method
	//*****static keyword*****
	//if we use static keyword, without creating object-- 
	//we can use that method present in the class
	
	public static String getname(String a ,String b)
	
	{
		
		String c =a+b;
		System.out.println(c);
	return c;
		//System.out.println();
		
		
	}
}

		
	
	
	
