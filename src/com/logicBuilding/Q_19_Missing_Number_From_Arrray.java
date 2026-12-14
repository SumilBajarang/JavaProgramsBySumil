package com.logicBuilding;

public class Q_19_Missing_Number_From_Arrray {
	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 5, 6, 7, 8 };
		int missingNo = getUsingApproachTwo(a);
		System.out.println(missingNo);
	}

	public static int getUsingApproachOne(int[] a) {
		int missingNum = 0;
		for (int num : a) {
			missingNum = missingNum ^ num;
		}
		for (int i = 1; i <= a.length + 1; i++) {
			missingNum = missingNum ^ i;
		}

		return missingNum;
	}

	public static int getUsingApproachTwo(int[] a) {
		int sum1 = 0;
		for (int num : a) {
			sum1 = sum1 + num;
		}
		int sum2 = 0;
		for (int i = 1; i <=a.length; i++) {
			sum2 = sum2 + i;
		}
		return sum1-sum2;
	}

}
