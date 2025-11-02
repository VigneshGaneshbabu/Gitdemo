package corejava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class returntypeJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		returntypeJava r = new returntypeJava();
		String e=r.dummy("tom", "emi");
		System.out.println(e);
	//	r.dummy(o, "shj");
		
		String j ="v";
		String i ="h";
		//String b =o;
		
		//System.out.println(b);
	}
	public String dummy(String a,String b)
	
	{
		String newname = a+b;
	//System.out.println(e);
	return newname;
	
		}
	
	
	
	
	
	
	

}

//IMP:**************
//1)If we are going to just print the function result then we need not to use return
//2)If we are going to use the function result somewhere then we need to use return
//Now where to use?
//In main method at any point of time we can use the stored variable(result of the 
		//function by creating a object and storing that result in a variable. W/o
		//return keyword this will not work out because once if we give return keyword we 
				//have to immediately inform the datatype in the method line instead of void,
				//the same dataype should be given for the variable which is going to be reused.
