package com.codegnan.controlstatements;

import java.util.Scanner;

public class SumofEvenandOdd {
	public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        int n = sc.nextInt();
		        sc.close();
		        int i = 1;
		        int evenSum = 0;
		        int oddSum = 0;
		        while (i <= n) {
		            if (i % 2 == 0) {
		                evenSum += i;
		            } else {
		                oddSum += i;
		            }
		            i++;
		        }
		        System.out.println("Sum of even numbers: " + evenSum);
		        System.out.println("Sum of odd numbers: " + oddSum);
		    }
	}


