package practiseProgramsForInterviews;

import java.util.HashMap;
import java.util.Map;

public class OccurancesOfEachElement {

	public static void main(String[] args) {

		int a[] = { 1, 5, 5, 6, 3, 2, 2, 1, 6, 3 };

		HashMap<Integer, Integer> h = new HashMap<>();

		for (int i = 0; i < a.length; i++) {
			int ele = a[i];
			if (h.containsKey(ele)) {
				h.put(ele, h.get(ele) + 1);
			} else
				h.put(ele, 1);
		}
		for (Map.Entry<Integer, Integer> entry : h.entrySet())
			System.out.println(entry);
	}
}
