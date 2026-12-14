package com.logicBuilding;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class Q_20_Reverse_An_Array {

	public static void main(String[] args) {
		int [] a= {3,5,1,7,5};
		int [] b=new int[a.length];
		int newIndex=0;
		for(int i=a.length-1;i>=0;i--) {
			b[newIndex]=a[i];
			newIndex++;
		} 
		a=b;
		System.out.println(Arrays.toString(a));
		
	}

}
