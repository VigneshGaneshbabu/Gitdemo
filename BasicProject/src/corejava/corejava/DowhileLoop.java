package corejava.corejava;

public class DowhileLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*What is do while Loop?
		 A logic or function should be repeated again 
		We have a while loop then why do while loop?
		 It wont check the condition to enter the loop, so at  least one execution should be expected
		 Note:-It will keep on looping so we have to give a stopping condition*/
	
		int j =10;
		
		do {
			
			System.out.println(j);//One execution
			j++;                  //Increment Happens
		} 
		while (j<15);           //check the condition it passed so executed
	
		

		int k =10;
		
		do {
			
			System.out.println(k);//One execution
			k++;                  //Increment Happens
		} while (k<5);           //check the condition it failed so execution stopped
	
		
	}
	
	
	
	

}




