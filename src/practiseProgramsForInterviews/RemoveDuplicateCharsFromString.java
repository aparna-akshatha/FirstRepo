package practiseProgramsForInterviews;

import java.util.HashSet;
import java.util.Set;

//UserDefined method
public class RemoveDuplicateCharsFromString {
	
	public static String removeDuplicateChar(String s) {
		Set<Character> set = new HashSet<>();
		StringBuilder sb = new StringBuilder();
		
		for(int i=0; i<s.length();i++) {
			Character c = s.charAt(i);
			if(!set.contains(c)) {
				set.add(c);
				sb.append(c);
			}
		}
		return sb.toString();
	}

//Main Method
public static void main(String[] args) {
	String str = "HAPPY";
	System.out.println(removeDuplicateChar(str));
		}
}
