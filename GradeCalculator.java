package com.codegnan.fundamentals;

import java.util.Scanner;

public class GradeCalculator {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the Marks of the student:");
		double marks=scanner.nextDouble();
char result= (marks>=90)?'O':(marks>=80)?'S':(marks>=70)?'A':(marks>=60)?'B':(marks>=50)?'C':(marks>=40)?'D':'F';
		System.out.println("the result is"+result + "   "+marks);
		scanner.close();

	}

}
