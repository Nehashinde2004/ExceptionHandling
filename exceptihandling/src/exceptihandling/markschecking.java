package exceptihandling;

import java.util.Scanner;
 class invalidinputException extends Exception{
	 public invalidinputException (String message) {
	        super(message);
	    }
}
public class markschecking {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println(" number:");
	int num=sc.nextInt();
	
	try {
		if(num>=35) {
			System.out.println("pass");
		}
		else {
			throw new invalidinputException ("invalid input");
		}
	}
	catch(invalidinputException e) {
		e.printStackTrace();
	}
}
}
