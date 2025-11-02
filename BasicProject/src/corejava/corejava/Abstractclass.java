package corejava.corejava;

public abstract class Abstractclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//what is abstract class?
				
	//*A class which have both abstract methods and non-abstarct methods 
	 //* are called abstract class.
	
	 //100% abstraction is not possible in abstract class if so it becomes interface.
				
	// public,protected can be used as access specifier except private 
		//very important it is to 
		//add unimplemented methods to write the logic in its child class otherwise the child will throw error when compiling
		

}
	
	
	public void cartype()
	{
		
		System.out.println("cartype");
		
	}
	
	public abstract void color();
	
	
	public void engine()
	{
		System.out.println("engine");
	}
	
	
	
}


