package com.logicBuilding;

import java.util.Arrays;

public class Q_23_TwoPointerTechnique {
	public static void main(String[] args) {
		int [] inputArray= {3,5,7,8,2,11};
		int left=0;
		int right=inputArray.length-1;
		while(right>left) {
			int temp=inputArray[left];
			inputArray[left]=inputArray[right];
			inputArray[right]=temp;
			left++;
			right--;
		}
		System.out.println(Arrays.toString(inputArray));
		
		
	}
}
/* 



*/

