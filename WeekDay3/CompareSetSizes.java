import java.util.*;

public class CompareSetSizes {
    public static void main(String[] args) {
        
        // Creating sets
        HashSet<Integer> hashSet = new HashSet<>();
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>();
        TreeSet<Integer> treeSet = new TreeSet<>();
        
        // Numbers to add
        int[] numbers = {10, 20, 30, 20, 40, 10};
        
        // Adding elements
        for(int num : numbers) {
            hashSet.add(num);
            linkedHashSet.add(num);
            treeSet.add(num);
        }
        
        // Printing sets
        System.out.println("HashSet: " + hashSet);
        System.out.println("LinkedHashSet: " + linkedHashSet);
        System.out.println("TreeSet: " + treeSet);
        
        // Printing sizes
        System.out.println("HashSet Size: " + hashSet.size());
        System.out.println("LinkedHashSet Size: " + linkedHashSet.size());
        System.out.println("TreeSet Size: " + treeSet.size());
    }
}