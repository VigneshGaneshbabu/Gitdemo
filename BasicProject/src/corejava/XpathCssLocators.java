package corejava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathCssLocators {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		// TODO Auto-generated method stub
		
		driver.findElement(By.xpath(""));
		
	/*	There are different ways to find locators in selenium:-
		*By.id
		*By.className
		*By.name
		*By.tagName
		*By.LinkText
		*By.partialLinkText	
		
		*By.xpath
	*By.cssSelector
		
		
	****************xpath*********************
			1)*****when using known (elementname or tagname) and attributes:-

				 //tagname[@attname ='value'] or //*[@attname ='value']
	****************************************************************		
				
		2)**********when using multiple attributes
				2) //tagname[@attname1='value1'][@attname2 ='value2']
				
				
				********when exact text is known
				4)  //tagname[text()='exact text']
				
				********when start of the text is known
				5)  //tagname[starts-with(text();'start text')]
				
				********if value changes dynamically
				6) ///tagname[contains(@attname;'exact text')]
				

				********if value changes dynamically?? but starting is constant
				7)  //tagname[starts-with(@attname;'start text')]

				
			***************xpath with axes***************

			
			***********Finding parent************
				1) known xpath/parent::tagname
				             or
				      syntax:-  //known xpath/tagname
				             or
				
				      syntax:-//parenttagnmae /childtagname
				
		        ***********Finding child***********
				1) known xpath/child::tagname
		                      or
				     syntax:-    //known xpath/tagname
		    

		            ***********Finding following
				1)  known xpath/following::tagname 
				
		            ***********Finding preceding
				1) known xpath/preceding::tagname
				
		            ***********Finding following-sibling
		                     1) known xpath/preceding::tagname
		 
		              ***********Finding preceding-siblings
			        1) known xpath/preceding-siblings::tagname
			
			
		
		
	For css selectors tagname is optional 
		Use * mark if you dont know the tagname 
		
		***********CSS LOCATORS
		
		1)tag id---->tag#idname
		2)tag class--->tag.classname
		3)tag attribute-->tag[attribute='value']
		4)tag class attribute-->tag.class[attribute='value']
		5)only using tagname ----> parenttagname space childtagname
		6)if value changes dynamically??
		
		we can use two types
		            tagname[attname*='value which contains']
		             //tagname[attname^='prefix of the value']
		
		
		*/

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
