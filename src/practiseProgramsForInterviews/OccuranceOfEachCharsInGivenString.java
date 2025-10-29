package practiseProgramsForInterviews;

import java.util.HashMap;
import java.util.Map;

public class OccuranceOfEachCharsInGivenString {
	public static void main(String[] args) {
		String s = "I LoVE My COUntRY INdiA";
	    String s1 = s.toUpperCase();

		HashMap<Character, Integer> ch = new HashMap<>();

		for (char c : s1.toCharArray()) {
			if (c == ' ') { // skip spaces
				continue;
			}
			if (ch.containsKey(c)) {
				ch.put(c, ch.get(c) + 1);
			} else {
				ch.put(c, 1);
			}
		}

		for (Map.Entry<Character, Integer> entry : ch.entrySet())
			System.out.println(entry.getKey() + " -> " + entry.getValue());
}
}