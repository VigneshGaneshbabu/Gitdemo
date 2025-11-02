package corejava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ivariables {
	
	int a =3;
	
	
	public void increment() {
		
		int a =5;
		System.out.println(a);

	}
	
	public void decrement() {
		System.out.println("a");

	}

	public static void main(String[] args) {
		Ivariables v = new Ivariables();
		v.increment();
		
	}

	}


