package com.dsa.string;

public class ReverseString {

    public static void main(String[] args) {

        String original = "Hello";
        String rev = "";

        for (int i = original.length() - 1; i >= 0; i--) {
            rev = rev + original.charAt(i);
        }

        System.out.println("Original String : " + original);
        System.out.println("Reverse String : " + rev);
    }
}
