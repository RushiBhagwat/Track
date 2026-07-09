package com.dsa.string;

public class ValidPalindrome {

    public static void main(String[] args) {

        String str = "A man, a plan, a canal: Panama";

        str = str.toLowerCase();

        String pal = "";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                pal = pal + ch;
            }
        }

        String rev = "";

        for (int i = pal.length() - 1; i >= 0; i--) {
            rev = rev + pal.charAt(i);
        }

        if (pal.equals(rev)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}