package com.codegnan.fundamentals;

import java.util.Scanner;

public class Areaofcircle {

	public static void main(String[] args) {
    Scanner scanner=new Scanner(System.in);
    System.out.println("Enter The radius");
    int radius =scanner.nextInt();
    double area= 3.14*radius*radius;
    System.out.println("The Area of The circle is:"+"  "+area);
    scanner.close();
    
    

	}

}
