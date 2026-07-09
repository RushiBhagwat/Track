package com.dsa.array;

public class MaxElement {

	public static void main(String[] args) {

		int[] num = { 2, 8, 6, 9, 4, 3 };
		int max = num[0];
		for (int i = 0; i < num.length; i++) {
			if (num[i] > max) {
				max = num[i];
			}
		}
		System.out.println("Maximum number from an array :" + max);
	}

}
