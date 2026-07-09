package com.dsa.string;

public class ReverseVowels {

	public static void main(String[] args) {

		String str = "Hello";
		String rev = "";
		char ch = ' ';
		for (int i = str.length() - 1; i >= 0; i--) {
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				rev = rev + str.charAt(i);
			}
		}
		System.out.println(rev);
	}
}
