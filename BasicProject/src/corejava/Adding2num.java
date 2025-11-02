package corejava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Adding2num {

	
	
public int  method() {
	



int a = 5;
int b = 5;
int c = a+b;
//System.out.println(c);
return c;
}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Adding2num a = new Adding2num();
	int v=a.method();
	System.out.println(v);
	
	int d =10;
	int e =d+v;
	System.out.println(e);
		
	

}
}