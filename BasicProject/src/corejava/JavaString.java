package corejava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//*******String is an Object that represents the sequence of class******
		//*****Same value will not create any Variablememory******
		//This is called String Literal
		//Ex:-
		//String s = "Wikki";
		//String s1 ="Wikki";
		
		
 //**If we use new keyword same value will create Variable memory(because of new keyword)*******
		//Ex:-
		//String s2 = new String("Thara");
		//String s3 = new String("Thara");
		
		String s1 ="Wikki Rags Thara";
		String[] SplittedString =s1.split("Rags");
		System.out.println(SplittedString[0]);
		//System.out.println(SplittedString[1]);
		//System.out.println(SplittedString[2]);
		
		System.out.println(SplittedString[1].trim());
		
		//***********VERY IMPORTANT QUESTION**************
		//How to reverse a string?
		//Ex String = VIGNESHGANESHBABU
		
		String t = "THARAGANESHBABU";
		for (int i=t.length()-1;i>=0;i--)
			System.out.println(t.charAt(i));
	}
}
