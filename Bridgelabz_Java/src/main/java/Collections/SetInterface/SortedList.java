package Collections.SetInterface;

import java.util.*;

public class SortedList {
    public static List<Integer> toSortedList(Set<Integer>set){
         List<Integer> array=new ArrayList<>(set);
         Collections.sort(array);
         return array;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<Integer> set = new HashSet<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }

        System.out.println("Sorted list: " + toSortedList(set));

        sc.close();
    }
}
