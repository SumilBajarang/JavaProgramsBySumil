package com.logicBuilding;

import java.util.Scanner;

public class Q_06_PrintEvenWordsFromString {

	public static void main(String[] args) {
		String sentence = "Sachin is a cricketer";
		String[] words = sentence.split(" ");
		for (String word : words) {
			if((word.length())%2==0)
				System.out.println(word);
		}
	}

}
