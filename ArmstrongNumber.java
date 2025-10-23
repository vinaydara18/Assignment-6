package com.codegnan.controlstatements;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        int num = sc.nextInt();
		        sc.close();

		        int originalNum = num;
		        int result = 0;
		        int digits = String.valueOf(num).length();
		        while (num > 0) {
		            int digit = num % 10;
		            result += Math.pow(digit, digits);
		            num /= 10;
		        }
		        if (result == originalNum) {
		            System.out.println("Armstrong Number");
		        } else {
		            System.out.println("Not Armstrong");
		        }
		    }
	

	}


