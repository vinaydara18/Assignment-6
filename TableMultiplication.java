package com.codegnan.controlstatements;

import java.util.Scanner;

public class TableMultiplication {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int i = 1;
		System.out.println("Multipilication of num :");
		while (i <= 10) {
			System.out.println(num + " x " + i + " = " + (num * i));
			i++;
		}
		sc.close();
	}

}
