package javaSeprateInterview;

import java.util.Scanner;

public class Java7EvenOdd {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		int number = sc.nextInt();
		System.out.println("Enter Any Number");
		if(number % 2==0) {
			System.out.println(number + "is Even");
		}else {
			System.out.println(number + "is Odd");
		}
		
	}
}
