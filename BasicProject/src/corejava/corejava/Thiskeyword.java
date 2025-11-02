package corejava.corejava;

public class Thiskeyword {
	
	int a = 5;

	
	
	public void method() {
		int a =8;
		System.out.println(this.a);

	}
	
	public static void main(String[] args) {
		Thiskeyword s = new Thiskeyword();
		s.method();
		
		

	}

}

/* "This" keyword is used to access the class variable
  if it is overrided in compile time
For me:- If two variables with same name, but we need to use both the values then 
we can use this keyword to access the class variable*/
 