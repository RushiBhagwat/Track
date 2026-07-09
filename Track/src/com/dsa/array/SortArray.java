	package com.dsa.array;
	
	public class SortArray {
	
		public static void main(String[] args) {
			int num[] = { 3, 1, 5, 9, 6, 7, 0, 8, 2, 4 };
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
		}
	}
