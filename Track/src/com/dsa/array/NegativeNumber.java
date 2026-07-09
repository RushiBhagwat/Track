package com.dsa.array;

public class NegativeNumber {

	public static void main(String[] args) {
		int[] num = { 1, 4, 5, 9, -9, -2, -4 };

		for (int i = 0; i < num.length; i++) {
			if (num[i] > 0) // If (num[i] < 0) -> for negative number only
			{
				System.out.println("positive Number are : " + " " + num[i]);
			} else {
				System.out.println("Neagtive number are : " + " " + num[i]);
			}
		}

	}

}
