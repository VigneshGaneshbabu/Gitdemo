package corejava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class iFcondition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//int[] arr = new int[6];
		//or
		
		int[] arr = {1,2,3,4,5,6,100};
		
		for (int i = 0; i<arr.length; i++)
		{
			
			if(arr[i] %2 ==0)
			{
				System.out.println(arr[i]);
				
			}
			
			else
			{
		System.out.println(arr[i]  + " not multiple of 2 ");
			}
		
		
		}	
	}

}
