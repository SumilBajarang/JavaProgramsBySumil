package com.logicBuilding;

import java.util.Arrays;
import java.util.HashMap;

public class Q_24_FrequencyOfCharactersInString {
	public static void main(String[] args) {
		String s="madam";
		char [] ch=s.toCharArray();
		HashMap<Character,Integer> freqMap=new HashMap<Character,Integer>();
		for(char eachChar:ch) {
			freqMap.put(eachChar, freqMap.getOrDefault(eachChar, 0)+1);	
		}
		for(char eachCHar:freqMap.keySet()) {
			System.out.println(eachCHar+"-"+freqMap.get(eachCHar));
		}
	}
}
/* 



*/

