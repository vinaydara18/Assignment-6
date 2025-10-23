package com.codegnan.controlstatements;

import java.util.Scanner;

public class SumofDigits {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int number=sc.nextInt();
		int sum=0;
		while(number>0) {
			int lastDigit=number%10;
			sum+=lastDigit;
			number/=10;
		}
		System.out.println(+sum);
		sc.close();
	}

}
