package com.codegnan.fundamentals;

import java.util.Scanner;

public class TaxiFareCaluculator {

	public static void main(String[] args) {
             Scanner scanner= new Scanner(System.in);
             System.out.println("Enter The Distance Travelled in Kilometres");
             int dist= scanner.nextInt();
             double fare=(dist<=2)?50:(dist<=10)?(50+(dist-2)*15):(50+(8*15)+(dist-10)*10);
             double discount=fare*0.05;
             double PayableAmount= fare-discount;
             fare= (dist>20)?PayableAmount:fare;
             System.out.println("The Total Fare is:"+fare);
             scanner.close();
             

	}

}
