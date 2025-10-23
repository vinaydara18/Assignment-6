package com.codegnan.controlstatements;

import java.util.Scanner;

public class FibonacciNumber {
	public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        // Read number of terms
		        int n = sc.nextInt();
		        sc.close();
		        int first = 0, second = 1;
		        int count = 1;
		        do {
		            System.out.print(first);

		            if (count < n) {
		                System.out.print(" ");
		            }

		            int next = first + second;
		            first = second;
		            second = next;

		            count++;
		        } while (count <= n);
		    }
		


	}


