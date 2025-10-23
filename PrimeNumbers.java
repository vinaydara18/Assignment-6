package com.codegnan.controlstatements;

import java.util.Scanner;

public class PrimeNumbers {
	public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        int n = sc.nextInt();
		        sc.close();
		        int num = 2;
		        while (num <= n) {
		            boolean isPrime = true;
		            int i = 2;
		            while (i <= num / 2) {
		                if (num % i == 0) {
		                    isPrime = false;
		                    break;
		                }
		                i++;
		            }
		            if (isPrime) {
		                System.out.print(num + " ");
		            }

		            num++;
		        }
		    }
		


	}


