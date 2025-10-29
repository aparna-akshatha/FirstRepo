package practiseProgramsForInterviews;

import java.util.HashSet;

public class RemoveDuplicatesFromStringArray {
    public static void main(String[] args) {
        
        String[] arr = { "JAVA", "MAVA" , "BAVA" , "JAVA" };
        
        HashSet<String> unique = new HashSet<>();
        HashSet<String> duplicates = new HashSet<>();
        
        for (String str : arr) {
            if (!unique.add(str)) {
// If add() returns false, it means element already exists
                duplicates.add(str);
            }
        }
        System.out.println("Unique elements: " + unique);
        System.out.println("Duplicate elements: " + duplicates);
    }
}
