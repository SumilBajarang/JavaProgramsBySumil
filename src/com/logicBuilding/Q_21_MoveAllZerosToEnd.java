package com.logicBuilding;

import java.util.Arrays;

public class Q_21_MoveAllZerosToEnd {
	public static void main(String[] args) {
		int [] a= {1,0,2,0,3,0};
		int nonZeroIndex=0;
		for(int current=0;current<=a.length-1;current++) {
			if(a[current]!=0) {
				int temp=a[current];
				a[current]=a[nonZeroIndex];
				a[nonZeroIndex]=temp;
				nonZeroIndex++;
			}
		}
		System.out.println(Arrays.toString(a));
		
	}
}
/* 



*/

