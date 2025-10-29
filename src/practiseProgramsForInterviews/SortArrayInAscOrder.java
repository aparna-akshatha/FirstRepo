package practiseProgramsForInterviews;

public class SortArrayInAscOrder {

	public static void main(String[] args) {

		int[] arr = { 12, 11, 14, 13, 15, 16 };

		System.out.println("Array elements after sorting");

		for (int i = 0; i < arr.length; i++) {
			for (int j = i+1; j < arr.length; j++) {
				System.out.println("i= "+i);
				System.out.println("j= "+j);
				int temp = 0;
				if (arr[i] > arr[j]) {
					System.out.println("Array of i: "+arr[i]+" & Array of j: "+arr[j]);
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
					System.out.println("Array of i: "+arr[i]+" Array of j: "+arr[j]+" & Array of temp: "+temp);
				}
			}
			System.out.println(arr[i]);
		}
	}
}
