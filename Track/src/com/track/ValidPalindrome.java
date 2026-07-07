package com.track;

public class ValidPalindrome {

	public static void main(String[] args) {

		String pal = "A man, a plan, a canal: Panama";

		String str = pal.trim().toLowerCase();
		String rev = "";

		for (int i = str.length() - 1; i >= 0; i--) {
			rev = rev + str.charAt(i);
		}
		if (str.matches(rev)) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not Palindrome");
		}
	}

}
