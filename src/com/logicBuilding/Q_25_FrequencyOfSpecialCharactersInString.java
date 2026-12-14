package com.logicBuilding;

import java.util.Arrays;
import java.util.HashMap;

public class Q_25_FrequencyOfSpecialCharactersInString {
	public static void main(String[] args) {
		String s="madam#@!@!@!";
		char [] ch=s.toCharArray();
		HashMap<Character,Integer> freqMap=new HashMap<Character,Integer>();
		for(char eachChar:ch) {
			boolean isSpecial=(!((eachChar >= 'a' && eachChar <= 'z') ||
				      (eachChar >= 'A' && eachChar <= 'Z') ||
				      (eachChar >= '0' && eachChar <= '9')));
			if(isSpecial) {
				if(freqMap.containsKey(eachChar)) {
					freqMap.put(eachChar, freqMap.get(eachChar)+1);
				}
				else {
					freqMap.put(eachChar, 1);
				}
			}
		}
		for(char eachCHar:freqMap.keySet()) {
			System.out.println(eachCHar+"-"+freqMap.get(eachCHar));
		}
	}
}
/* 



*/
