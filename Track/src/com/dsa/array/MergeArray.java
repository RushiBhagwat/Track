package com.dsa.array;

public class MergeArray {
	public static void main(String[] args) {
		int[] num1 = { 4, 8, 7 };
		int[] num2 = { 3, 6, 1 };

		int[] merge = new int[num1.length + num2.length];

		for (int i = 0; i < num1.length; i++) {
			merge[i] = num1[i];
		}
		for (int i = 0; i < num2.length; i++) {
			merge[num1.length + i] = num2[i];
		}
		for (int arr : merge) {
			System.out.println(arr);
		}
	}

}
