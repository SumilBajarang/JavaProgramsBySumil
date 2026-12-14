package com.logicBuilding;

public class Q_16_PatternPrinting_2 {
	public static void main(String[] args) {
		int numberOfRows=5;
		for(int i=1;i<=numberOfRows;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print((char)('a'+j-1)+" ");
			}
			System.out.println();
		}

	}
}
/* 

a
ab
abc
abcd
abcde


*/

