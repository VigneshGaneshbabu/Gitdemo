package corejava.corejava;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TryCatch {
	
	
	

	public static void main(String[] args) {
		try
		{
		int a =0;
		int b =10;
		int c = b/a;
		System.out.println(c);
		
		}
		

		catch(ArithmeticException e)
		{
			//e.printStackTrace();
			System.out.println("im a error iin catch block");
			
		}
			
		// TODO Auto-generated method stub
		
		
		finally {
			System.out.println("understand the finally block wikki");
		}




	}
	}

