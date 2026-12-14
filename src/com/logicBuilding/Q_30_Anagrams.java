package com.logicBuilding;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Q_30_Anagrams {
	public static void main(String[] args) {
		String s1="cat";
		String s2="act";
		boolean flag=true;
		if(s1.length()!=s2.length())
			flag=false;
		for(int i=0;i<=s1.length()-1;i++) {
			String ch=s1.charAt(i)+"";
			if(s2.contains(ch)) {
				s2.replaceFirst(ch,"");
			}
			else
				flag=false;
		}
		if(flag)
			System.out.println("Anagrams");
		else
			System.out.println("not Anagrams");
		

	}


}
/* 



*/
