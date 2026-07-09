package com.dsa.string;

import java.util.Scanner;

public class CountVowels {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your String");
		String str = sc.nextLine();

		int count = 0;
		char ch = ' ';

		for (int i = 0; i < str.length(); i++) {
			ch = Character.toLowerCase(str.charAt(i));

			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				count++;

				System.out.println("Vowel = " + ch + " ");
			} else if(Character.isLetter(ch)) {
				System.out.println("Consonent = " + str.charAt(i));
			}
		}
		System.out.println("Vowels in the given String = " + count);
	}

}
