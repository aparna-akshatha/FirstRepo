package practiseProgramsForInterviews;

public class StringPalindrome {

	public static void main(String[] args) {
		String s = "AMMA";
		String rev = "";
		
		for(int i=s.length()-1; i>=0; i--) {
			rev += s.charAt(i);
		}
		if(s.equalsIgnoreCase(rev)) {
			System.out.println(rev+ " : Is Palindrome ");
		} else
			System.out.println(rev+ " : Is Not Palindrome");
	}
}
