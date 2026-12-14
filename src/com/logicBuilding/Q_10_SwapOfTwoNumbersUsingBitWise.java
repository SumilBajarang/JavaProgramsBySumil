package com.logicBuilding;

public class Q_10_SwapOfTwoNumbersUsingBitWise {

	public static void main(String[] args) {
		int a=10;
		int b=20;
		a=a^b;
		b=a^b;//a
		a=a^b;//b
		System.out.println("a="+a);
		System.out.println("b="+b);

	}

}

/*
Note:
=========

A  B   A|B (OR)   A^B (XOR)

0  0      0          0
0  1      1          1
1  0      1          1
1  1      1          0   ← Difference



Why is XOR used for swapping?

XOR has a special property:

x ^ x = 0
x ^ 0 = x
(x ^ y) ^ y = x
(x ^ y) ^ x = y




XOR Finding :

a = 10 ^ 20

  01010   (10)
^ 10100   (20)
-------
  11110   (30)

*/