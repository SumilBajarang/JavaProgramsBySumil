package com.logicBuilding;

import java.security.DomainCombiner;

public class Q_13_Palindrome {
	public static void main(String[] args) {
		int num = 121;
		int rev = getReverseUsingStringBuilder(num);
		if (rev == num)
			System.out.println("Number is palindrome");
		else
			System.out.println("Number is not palindrome");
	}

	public static int getReverseUsingLoop(int num) {
		int rev = 0;
		while (num > 0) {
			int mod = num % 10;
			num = num / 10;
			rev = rev * 10 + mod;
		}

		return rev;

	}
	
	public static int getReverseUsingStringBuilder(int num) {
		StringBuilder sb=new StringBuilder(String.valueOf(num));
		String number=sb.reverse().toString();
		return Integer.valueOf(number);

	}
}
