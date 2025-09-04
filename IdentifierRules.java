
/**********************************************************************
  
  Program Title : Demonstrating Identifier Rules in Java
  File Name: "IdentifierRules.java"
  
  Programmer : Sathish Sarma
  Contact Details : sathish.sarma@newinti.edu.my
  Date : 04 September 2025
  
 **********************************************************************/
 
// Intentionally incorrect program to demonstrate invalid Java identifiers.

class SwitchDemo{
	String SwitchStatus = "On";
	
}

public class IdentifierRules {
	
    public static void start1() { 
		System.out.println("Static Method Output");
	}

    public static void main(String[] args) {

        int secondPlace = 2;
        //int 2ndPlace = 2;

        int firstname = 10;
        //int first name = 10;

        int price = 99;
        //int price# = 99;
		int user_name = 25;
		//int user-name = 25;

		int classValue = 1;
		//int class = 1;
		int doubleValue = 3;
		//int double = 3;

        int Score = 10;
        System.out.println(Score);
		
		System.out.println("This program is executed after all errors are rectified.");


       start1();
       //1start();
    }

}
