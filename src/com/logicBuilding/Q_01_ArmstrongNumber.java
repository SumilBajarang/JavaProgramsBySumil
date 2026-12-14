package com.logicBuilding;

public class Q_01_ArmstrongNumber {

	public static void main(String[] args) {
		int num = 153;
		int copyNum = num;
		int armStrongNum = 0;
		while (copyNum > 0) {
			int lastDigit = copyNum % 10;
			armStrongNum = armStrongNum + lastDigit * lastDigit * lastDigit;
			copyNum = copyNum / 10;
		}
		if (num == armStrongNum)
			System.out.println("Number is armstrong");
		else
			System.out.println("Number is not armstrong");

	}

}
