package corejava.corejava;

public class ChildSuperClass extends ParentSuperKeywordClass {

	String name = "Rags";

	public void m1() {
		System.out.println(super.name);

	}

	public ChildSuperClass() {
		super(5, 3);

		System.out.println("I am a parent const");

	}

	public void method() {
		
		System.out.println("I am a parent class");

		super.method();
		

	}

	public static void main(String[] args) {

		ChildSuperClass s = new ChildSuperClass();
		// s.m1();
		// s.method();

	}

}


/*What is superkeyword in java?
		1) If two classes are inherited using extends keyword we can use the 
		parentclass variable and parentclass method or parent class constructor 
		using super keyword
		
		2) A parametrized constructor if we use it in child class or subclass 
		we should call it "first" in the child class or subclass constructor just by
		using "super()"keyword and also arguments needs to be passed 
		
		3) For non-parameterized const it is not mandatory to call it in the subclass,
		by default it will take it from the parent class and execute in the child class

         
For me:- In overriding concept only we can override but using superkewyord we can 
bring both the values*/

