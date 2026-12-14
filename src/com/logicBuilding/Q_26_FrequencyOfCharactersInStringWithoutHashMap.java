package com.logicBuilding;

import java.util.Arrays;
import java.util.HashMap;

public class Q_26_FrequencyOfCharactersInStringWithoutHashMap {
	public static void main(String[] args) {
		String s="madam";
		char [] inputArray=s.toCharArray();
		int [] frequencyArray=new int[256];
		for(char eachChar:inputArray) {
			frequencyArray[eachChar]=frequencyArray[eachChar]+1;
		}
		
		for(int i=0;i<=frequencyArray.length-1;i++) {
			if(frequencyArray[i]>0) {
				System.out.println((char)i+" "+frequencyArray[i]);
			}
		}
		
	}
}
/* 



*/

