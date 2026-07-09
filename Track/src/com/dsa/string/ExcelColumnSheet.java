package com.dsa.string;

public class ExcelColumnSheet {

	public String convertToTitle(int columnNumber) {
		StringBuilder sb = new StringBuilder();
		while (columnNumber > 0) {
			columnNumber--;

			int rem = columnNumber % 26;
			sb.append((char) ('A' + rem));

			columnNumber = columnNumber / 26;
		}
		return sb.reverse().toString();
	}

	public static void main(String[] argss) {
		ExcelColumnSheet es = new ExcelColumnSheet();
		String st = es.convertToTitle(1);
		System.out.println(st);
	}
}
