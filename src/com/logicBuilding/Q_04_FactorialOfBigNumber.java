package com.logicBuilding;

import java.math.BigInteger;

public class Q_04_FactorialOfBigNumber {
	public static void main(String[] args) {
		int num=50;
		BigInteger result=BigInteger.ONE;
		for(int i=1;i<=num;i++) {
			result=result.multiply(BigInteger.valueOf(i));
		}
		System.out.println(result);

	}
}


/*
Note:
=========



*/
