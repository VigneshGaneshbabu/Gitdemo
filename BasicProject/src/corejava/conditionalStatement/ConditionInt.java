package corejava.conditionalStatement;

public class ConditionInt {
	
	/*1)elseif should be used if we have mutiple condition
	 2) one block is true then the next blocks will not get executed	 
	 */
	
	static int i = 10;

	public static void main(String[] args) {

		if (i<5) 
		
		    {
			System.out.println("I can print");
			}
	
		else if(i<0) 
			
		    {
			System.out.println("I can print");
		    }
		
		else if(i<21)
			
		{
			System.out.println("I cannot print");
		}
		
		}
}




