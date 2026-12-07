package leetcode150;

import java.util.Scanner;

public class l111 {
	public static void main(String[] args) {
		Scanner scan= new Scanner(System.in);
		System.out.println("Enter the String: ");
		String s=scan.nextLine();
		
		if(validpal(s)) {
			System.out.println("Valid Palindrome");
		}
		else {
			System.out.println("Not Valid Palindrome");
		}
	}
	
	public static boolean validpal(String s) {
		s=s.toLowerCase();
		int left=0;
		int right=s.length()-1;
		while(left<right) {
			
			if(!Character.isLetterOrDigit(s.charAt(left))) {
				left++;
				continue;
			}
			
			if(!Character.isLetterOrDigit(s.charAt(right))) {
				right--;
				continue;
			}
			
			if(s.charAt(left)!=s.charAt(right)) {
				return false;
			}
			
			
			left++;
			right--;
		}
		return true;
	}

}
