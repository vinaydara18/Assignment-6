package com.codegnan.controlstatements;

import java.util.Scanner;

public class PalindromeCounter {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int upperLimit = scanner.nextInt();
		int currentNumber = 1;// iterator from 1 to n
		int palindromecount = 0;// counter to store number of palindromes.

		while (currentNumber <= upperLimit) {
			int originalNumber = currentNumber;// keep the original Number.
			int numberToReverse = originalNumber;// temporary variable for reversing
			int reversedNumber = 0;// store reversed number

			while (numberToReverse > 0) {
				int lastDigit = numberToReverse % 10;// extract last digit
				reversedNumber = reversedNumber * 10 + lastDigit;// append digit
				numberToReverse = numberToReverse / 10;// remove lastDigit
			}
			// check if the original and reversednumbers are same.
			if (originalNumber == reversedNumber) {
				palindromecount++;// increment the count if palindrome
			}
			currentNumber++;// move to the next number
		}
		System.out.println(palindromecount);
		scanner.close();
	}

}
