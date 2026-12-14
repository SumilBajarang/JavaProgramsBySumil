package com.logicBuilding;

public class Q_15_PatternPrinting_01 {
	public static void main(String[] args) {
		int numberOfRows=5;
		for(int i=1;i<=numberOfRows;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j);
			}
			System.out.println();
		}

	}
}
/* 

1
12
123
1234
12345


*/

