package com.logicBuilding;

import java.util.Arrays;

public class Q_22_LinearSearchingInArray {
	public static void main(String[] args) {
		int [] inputArray= {3,5,7,8,2,3};
		int key=8;
		boolean isPresent=false;
		int position=-1;
		for(int i=0;i<=inputArray.length-1;i++) {
			if(inputArray[i]==key) {
				isPresent=true;
				position=i;
				break;
			}
		}
		if(isPresent)
			System.out.println("Number found at "+position);
		else
			System.out.println("Number is not found");
			
		
		
		
	}
}
/* 



*/

