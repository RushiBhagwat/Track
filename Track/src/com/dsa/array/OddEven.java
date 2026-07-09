package com.dsa.array;

public class OddEven {

	public static void main(String[] args) {

		int[] num = { 6, 5, 4, 3, 0 };

		for (int i = 0; i < num.length; i++) {
			if (i % 2 == 0) {
				num[i] = num[i] + 10;
				System.out.println("Even Index = " + num[i]);
			} else {
				num[i] = num[i] * 2;
				System.out.println("Odd Index = " + num[i]);
			}
		}
	}

}
