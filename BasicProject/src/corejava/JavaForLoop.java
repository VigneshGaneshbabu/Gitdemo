package corejava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaForLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int [] arr = {1,2,3,4};
		
	for(int n = 0; n<4; n++)
	{
		System.out.println(arr[n]);
		
	}
		String[] str = {"wikki", "rags", "thara"};
		for(int s = 0; s<str.length; s++)
		
	{		
			System.out.println(str[s]);
		
	}
		
		
		//****************ENCHANCED FOR LOOP***************
		
		for (String e:str)
			//syntax (datatype refname:arrayname)
		{
			System.out.println(e);
}
	}
}

/*1)If we need Indexing then use for loop
 2) If we are "not"going to use the index then we can use "enchanced for loop" also called as for-each loop.
 
 */


	



