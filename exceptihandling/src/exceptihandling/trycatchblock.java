package exceptihandling;

import java.util.Scanner;

public class trycatchblock {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("1st number:");
		int num1=sc.nextInt();
		System.out.println("enter 2nd number:");
		int num2=sc.nextInt();
		try {
			int num3=num1/num2;
		System.out.println(num3);
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	

}
