package com.codegnan.fundamentals;

import java.util.Scanner;

public class IncomeTaxCalculator {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the Salary:");
		double Salary=scanner.nextDouble();
		double tax=(Salary<300000)?Salary*0.05:((Salary<=1000000)&&(Salary>=300000))?Salary*0.10:Salary*0.15;
		tax=(Salary>2000000)?Salary*0.14:tax;
		System.out.println("The Tax is:"+tax);
		scanner.close();

			
		}
		
		
		

	}


