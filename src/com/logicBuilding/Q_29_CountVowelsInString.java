package com.logicBuilding;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Q_29_CountVowelsInString {
	public static void main(String[] args) {
		String s="Hello World";
		spproach1(s);
		spproach2(s);

	}

	private static void spproach1(String inputString) {
		int count=0;
		String vowelString="aeiouAEIOU";
		for(int i=0;i<=inputString.length()-1;i++) {
			char eachChar=inputString.charAt(i);
			boolean isVowel=(vowelString.indexOf(eachChar)==-1)?false:true;
			if(isVowel)
				count++;
		}
		System.out.println(count);
		
	}
	
	private static void spproach2(String inputString) {
		int count=0;
		Set<Character> vowelSet=new HashSet<Character>();
		vowelSet.add('a');
		vowelSet.add('e');
		vowelSet.add('i');
		vowelSet.add('o');
		vowelSet.add('u');
		vowelSet.add('A');
		vowelSet.add('E');
		vowelSet.add('I');
		vowelSet.add('O');
		vowelSet.add('U');
		for(int i=0;i<=inputString.length()-1;i++) {
			char eachChar=inputString.charAt(i);
			boolean isVowel=(vowelSet.contains(eachChar))?true:false;
			if(isVowel)
				count++;
		}
		System.out.println(count);
		
	}
}
/* 



*/
