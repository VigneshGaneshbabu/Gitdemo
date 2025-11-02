package demopack;

import org.testng.annotations.Test;

public class Tnotes{

	
		
		
		@Test
		public void testnotes()
		{
			
			System.out.println("I am testngNotes");
			
		}
		

		
		/*1) With the help of testng we can control the flow adn execution of the test cases
	        using xml file.
	        
	    2) We can execute mutiple test in one class
	    3) we can inclue and excludes methods in a class using testng
	     4) We can group the test cases and run only the specific test 
	        cases when needed(Very important interview question used as smoke or regression)
		5) Differrent annotations in testng(very imp)
		    
		     @Test-->Runs the methods in the class
		    
		    @BeforeTest-->Executes first in the Testfolder[Testlevel]
		    @AfterTest-->Executes last in the Testfolder[Testlevel]
		    
		    
		    @BeforeMethod-->Executes repeatedly before every methods 
		                    in the specifically mentioned class[classlevel]
		    
		    @AfterMethod--->Executes repeatedly after every methods 
		                    in the specifically mentioned class[classlevel]
		    
		    
		    @BeforeSuite-->Executes first at the suite level[Suitelevel]
		    @AfterSuite-->Executes last at the suite level[Suitelevel]
		    
		    @BeforeClass-->Executes before the class[classlevel]
		    @AfterClass-->Executes after the  class[classlevel]
		    
		    Imp:-Annotations executes in the oreder of(for me:- STCM T MCTS)
		    
		    
		  6) (Attribute helper or dependencies) "dependsOnMthods"helps to organize the methods 
		    or testcases instead of executing in alphabetical orders
		    

		7) "Enabled=false" will helps to skip the specific method or testcase to skip
		   executing(Imp:Interview question)
		
		8)Parameterization concept:-
		  *Using parameters or dataprovider annotation
		what is the diff between parameters and data provider?
		     Ans:- A dataprovider annotation can send values to each testcases or methods
		         but parameters can send only at class level or testlevel
		
		9) Listeners-->"ITestListener" is an interface having multiple methods 
		                 which helps to execute different actions to the class
		     Diff between TestSucess Listener and After Method?
		            Testsuccess Listener block will get executed only if testcase pass
		            but after method block will execute even the test case fails.
		 
		 10)Running the test cases parallelly using "parallel" & "thread-count" keywords
	*/

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}
