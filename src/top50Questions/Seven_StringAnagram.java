package top50Questions;

import java.util.Arrays;

public class Seven_StringAnagram {

	public static void main(String[] args) {
		String str1 = "heart";
		String str2 = "earth";
		char ch1 [] = str1.toLowerCase().toCharArray();
		char ch2 [] = str2.toLowerCase().toCharArray();
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		if(Arrays.equals(ch1,ch2)) {
			System.out.println("Given Strings are anagram");
		}else {
			System.out.println("Given strings are not anagram");
		}
	}

}
