package com.logicBuilding;

import java.util.Arrays;
import java.util.HashMap;

public class Q_28_FindSecondLargestFromArray {
	public static void main(String[] args) {
		int[] a = { 11, 9, 6, 3 };
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MAX_VALUE;
		for (int number : a) {
			if (number > largest) {
				secondLargest = largest;
				largest = number;
			} else if (number > secondLargest && number != largest) {
				secondLargest = number;
			}

		}
		System.out.println("secondLargest :"+secondLargest);

	}
}
/* 



*/
