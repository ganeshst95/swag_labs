package javapgm;

import java.util.Scanner;

public class reverse_string {

	public static void main(String[] args) {

		//String str = "Ganesh";



		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String : ");
		String str = sc.nextLine();
		String rev = "";
		for(int i = str.length()-1; i>=0; i--)
		{
			rev = rev + str.charAt(i);
		}
		System.out.println("Reverse string is "+ rev );

	}


}
