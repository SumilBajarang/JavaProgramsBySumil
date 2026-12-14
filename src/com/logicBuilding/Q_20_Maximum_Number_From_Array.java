package com.logicBuilding;

import java.util.LinkedHashSet;

public class Q_20_Maximum_Number_From_Array {

	public static void main(String[] args) {
		int [] a= {3,5,1,7,5};
		int max=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]>max)
				max=a[i];
		}
		System.out.println("Max number is "+max);
		
	}

}
