package com.dsa.string;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {

	public List<String> fizzbuzz(int n) {
		List<String> answer = new ArrayList<>();
		{
			for (int i = 1; i <= n; i++) {
				if (i % 3 == 0 && i % 5 == 0) {
					answer.add("FizzBuzz");
				} else if (i % 3 == 0) {
					answer.add("Fizz");
				} else if (i % 5 == 0) {
					answer.add("Buzz");
				} else {
					answer.add(String.valueOf(i));
				}
			}
			return answer;
		}
	}

	public static void main(String[] args) {
		FizzBuzz fb = new FizzBuzz();
		
		List<String> result = fb.fizzbuzz(30);
		
		System.out.println(result);
	}
}