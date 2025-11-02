package corejava.collectionsjava;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListexample {
	
	/*
	       1) ArrayList is a class in List Interface[List is an Interface present in a collection framework]
	       2)Dynamically we can change the size of an array and also we have various methods which can be accessed to achieve 
	           various fucntionality but it is not possible in array
	           
	       3) Duplicate values are allowed in ArrayList
	       4) it follows sequential flow.    
	       5)Mainly used for search operations
	       6) DS is resizable automatically
	       7) Is not synchronized and no thread safe.[Ex: when a program is doing something if we add a new functionality it will get 
	       disturbed]
	  
*/
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> a = new ArrayList<String>();
		a.add("wikki");
		a.add("rags");
		a.add("thara");
		
		
				//System.out.println(a);
		
	/*for( String s:a);
	System.out.println(a);*/

	}
	}

