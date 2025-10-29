package practiseProgramsForInterviews;

public class SecondSmallestNumber {

	public static void main(String[] args) {
		int num[] = {2,8,8,9,5};
		
		int smallest = num[0];
		int secSmallest = num[0];
		
		for(int i=0;i<num.length;i++) {
			if(num[i]<smallest) {
				smallest=num[i];
				secSmallest=smallest;
			}
		if(num[i]>secSmallest && num[i]<smallest) {
			secSmallest =num[i];
		}
		}
		System.out.println(secSmallest);
	}
}
