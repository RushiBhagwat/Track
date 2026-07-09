package com.dsa.array;

public class SecondLargest {

	public static void main(String[] args) {

		int[] num = { 12, 54, 67, 3, 56, 90 };

		int max = num[0];
		for (int i = 0; i < num.length - 1; i++) {
			for (int j = 0; j < num.length - 1 - i; j++) {
				if (num[j] > num[j + 1]) {
					int temp = num[j];
					num[j] = num[j + 1];
					num[j + 1] = temp;
				}
			}
		}
		System.out.print("Sorted Array = ");
		for (int sort : num) {
			System.out.print(sort + " ");
		}
		System.out.println();
		System.out.println("Second Largest Element = " + num[num.length - 2]);
	}

}
