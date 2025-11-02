package corejava;

import java.util.Arrays;
import java.util.stream.IntStream;

public class JavaArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// **********Array***********
		/*
		 * collection of values in a variable, that variable is array; How to Declare a
		 * Array?? Datatype[] arrayname = new Datatype(no.of values); or******
		 * Datatype[] arrayname = values ****** Both are correct new allocates a memory
		 * for the variable
		 */

		int[] arr1 = new int[6];
		arr1[0] = 5;
		arr1[1] = 1;
		arr1[2] = 4;
		arr1[3] = 3;
		arr1[4] = 5;
		arr1[5] = 5;
		
		/*1) print all the values wich contains 5;
2) Looping should be done
	so*/
	for (int i = 0; i < arr1.length; i++) {
		
	if (arr1[i]==5) {
		
	
	System.out.println(i);
	}
	//System.out.println(arr1[4]);
	//System.out.println(arr1[5]);
	}
		//System.out.println(arr1[4]);
		
	IntStream a =Arrays.stream(arr1);
	a.findAny().equals(5);
	
	
	
	
	
	
	
		
		/*IntStream h=Arrays.stream(arr1);
		h.forEach(s->System.out.println(s));*/
		
		
		// Another way of array syntax

		// Datatype[] arrayname = {values}
		//int[] i = { 1, 2, 3, 4, 5 };
		
		
		//System.out.println(i[2]);

		
		// another way without proving size just values
		//int[] t = { 1, 2, 3, 4 };
		
		     //for (int e:t)
		//System.out.println(e);
		
		
		

	}
}
