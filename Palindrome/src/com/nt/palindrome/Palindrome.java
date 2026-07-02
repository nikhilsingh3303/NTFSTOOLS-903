package com.nt.palindrome;

import java.util.Scanner;

public class Palindrome {
	


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Number: " );
		int n = sc.nextInt();
		
	   int x = n;
		
		if(x<0) {
			System.out.println("False Value");
		}
		
	
		int revNum = 0;
		
		while(n>0) {
			int rem = n%10;
			revNum = revNum*10+rem;
			n = n/10;
		}
		
		if(revNum==x) {
			System.out.println("Palindrome..");
		} else {
			System.out.println("Not a Palindrome..");
		}
		
		sc.close();
		

	}

}
