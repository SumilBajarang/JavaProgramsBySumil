package com.logicBuilding;

public class Q_02_CountLengthOfLastWordInString {
	public static void main(String[] args) {
		String s = " Sumil Parida ";
		int count=0;
		char[] ch=s.toCharArray();
		for(int i=ch.length-1;i>=0;i--) {
			if(ch[i]!=' ') 
				count=count+1;
			else if(count>0) {
				System.out.println(count);
				break;
			}
		}
	}

}
