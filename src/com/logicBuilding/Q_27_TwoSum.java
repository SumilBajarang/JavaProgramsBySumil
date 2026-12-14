package com.logicBuilding;

import java.util.Arrays;
import java.util.HashMap;

public class Q_27_TwoSum {
	public static void main(String[] args) {
		int [] a= {11,2,3,7,4};
		int target=9;
		int[] twoSum=calculateTwoSum(a,target);
		System.out.println(Arrays.toString(twoSum));
		
	}

	private static int[] calculateTwoSum(int[] a,int target) {
		HashMap<Integer,Integer> map=new HashMap<Integer,Integer>();
		for(int i=0;i<=a.length-1;i++) {
			int complement=target-a[i];
			if(map.containsKey(complement)) {
				int [] result=new int[2];
				result[0]=map.get(complement);
				result[1]=i;
				return result;
			}
			else {
				map.put(a[i], i);
			}
		}
		
		
		return null;
	}
	
	
}
/* 



*/

