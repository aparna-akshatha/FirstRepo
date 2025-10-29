package practiseProgramsForInterviews;

public class SecondLargestInArray {

	public static void main(String[] args) {
		int num[] = { 2, 5, 6, 7 };

		int n = num.length;
		int highest = num[0];
		int secHighest = num[0];

		for (int i = 0; i < n; i++) {
			if (num[i] > highest) {
				secHighest = highest;
				highest = num[i];
			}
			if (num[i] < highest && num[i] > secHighest) {
				secHighest = num[i];
			}
		}
		System.out.println(secHighest);
	}
}
