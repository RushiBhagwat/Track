package com.dsa.array;

public class SingleNumber {
	public static void main(String[] args) {
		int[] num = { 1, 2, 3, 3, 2 };

		int index = 0;
		for (int i = 0; i < num.length; i++) {
			index = index ^ num[i];
		}
		System.out.println("Single Number : " + index);
	}
}
