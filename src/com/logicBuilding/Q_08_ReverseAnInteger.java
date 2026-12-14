package com.logicBuilding;

public class Q_08_ReverseAnInteger {

	public static void main(String[] args) {
		int number=121;
		int lastDigit;
		int rev=0;
		while(number!=0) {
			lastDigit=number%10;
			
			// Overflow check -2147483648  to  2147483647
            if (rev > Integer.MAX_VALUE / 10 ||
               (rev == Integer.MAX_VALUE / 10 && lastDigit > 7)) {
                System.out.println("Overflow");
                return;
            }

            if (rev < Integer.MIN_VALUE / 10 ||
               (rev == Integer.MIN_VALUE / 10 && lastDigit < -8)) {
                System.out.println("Overflow");
                return;
            }
			
			rev=rev*10+lastDigit;
			number=number/10;
		}
		System.out.println(rev);

	}

}

/*
Note:
=========

Input x=123;
Output x=321;

Example 2:
Input x=-123;
Output x=-321;

Example 3:
Input x=120;
Output x=21;


-Local variable always created inside stack memory when created insid emethods
-never initialized automatically with default value
-Understand how to check overflow from chat gpt

*/