package com.dsa.array;

public class SortedSquares {

	public static void main(String[] args) {
		int[] num = { 13, 19, 15, 21, 30, 12, 40, -90 };

		System.out.println("Sorted Square Array = ");
		for (int i = 0; i < num.length; i++) {

			System.out.print(num[i] * num[i] + " ");
		}
		System.out.println();

		for (int i = 0; i < num.length - 1; i++) {
			for (int j = 0; j < num.length - 1 - i; j++) {
				if (num[j] > num[j + 1]) {
					int temp = num[j];
					num[j] = num[j + 1];
					num[j + 1] = temp;
				}
			}
		}
		System.out.println("Sorted Array = ");
		for (int arr : num) {
			System.out.print(arr + " ");
		}
		System.out.println();
	}
}
