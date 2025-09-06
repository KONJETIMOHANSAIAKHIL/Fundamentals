package com.codegnan.fundamentals;

import java.util.Scanner;

public class ArithmeticOperatorsDemo {

	public static void main(String[] args) {
		/*System.out.println(10/2);//5
		System.out.println(0.0/0);
		int a=10,b=20,c=30;
		 String d="codegnan";
		System.out.println(a+b+c+d);
		System.out.println(b+c+d+a);
		System.out.println(c+d+a+b);
		System.out.println(d+a+b+c);*/
		Scanner scanner=new Scanner(System.in);
		/*System.out.println("enter the number");
		int num = scanner.nextInt();
		String result=num%2==1?"number is odd":"number is even";
		System.out.println(result);*/
		System.out.println("Enter the Character:");
		char ch=scanner.next() .charAt(0);
		System.out.println(+ch);
		scanner.close();
		
		
		

	}

}
