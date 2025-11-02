 package corejava.corejava;

import modifierPackage.Modifiertraining;

public class JavaModifiers extends Modifiertraining {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		/*What are the access modifiers in java?
				*Public-if variables & methods are public then it can be used anywherelse no restrictions by simply creating obj
				         of that class
				         
				*private-only within the class we cannot do anything with those variables or methods 
				
				*protected-can be accessed in other packages only if the class is extended
				*default-only only accessed within the package eventhough the class is extended it will not work */
	
		
		//JavaModifiers p = new JavaModifiers();
		Parentmodifier a = new Parentmodifier();
		a.m1();
		JavaModifiers m = new JavaModifiers();
		m.m2();
		
		
	
		
	}

}
