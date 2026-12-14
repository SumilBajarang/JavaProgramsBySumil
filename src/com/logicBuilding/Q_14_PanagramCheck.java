package com.logicBuilding;

public class Q_14_PanagramCheck {

	public static void main(String[] args) {
		String s1 = "The quick brown fox jumps over the lazy dog";
		s1.replaceFirst(s1, s1);
		s1 = s1.toLowerCase();
		if (s1.length() < 26) {
			System.out.println("Sentence is not panagram");
			return;
		}
		for (char ch2 = 'a'; ch2 <= 'z'; ch2++) {
			if (s1.indexOf(ch2) == -1) {
				System.out.println("Sentence is not panagram");
				return;
			}
		}
		System.out.println("Sentence is panagram");

	}

}
