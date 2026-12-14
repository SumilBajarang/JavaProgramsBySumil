package com.logicBuilding;

public class Q_17_PatternPrinting_3 {
	public static void main(String[] args) {
		int numberOfRows=5;
		for(int i=1;i<=numberOfRows;i++) {
			for(int j=1;j<=i;j++) {
				if(j==1||j==i||i==numberOfRows)
					System.out.print(j);
				else
					System.out.print(" ");
					
			}
			System.out.println();
		}

	}
}
/* 

1
12
1 3
1  4
12345


*/

