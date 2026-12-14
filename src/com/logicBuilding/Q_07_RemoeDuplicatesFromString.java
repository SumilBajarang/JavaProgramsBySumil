package com.logicBuilding;

import java.util.LinkedHashSet;

public class Q_07_RemoeDuplicatesFromString {

	public static void main(String[] args) {
		LinkedHashSet<Character> set = new LinkedHashSet<Character>();
		String s = "ababc";
		char[] chArray = s.toCharArray();
		StringBuilder sb = new StringBuilder();
		for (char character : chArray) {
			if (set.add(character))
				sb.append(character);
		}
		System.out.println(sb);
	}

}
