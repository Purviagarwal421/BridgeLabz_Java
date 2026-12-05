package Collections.SetInterface;

import java.util.HashSet;
import java.util.Set;

public class EqualityCheck {
    public static boolean isEqual(Set<Integer> setA,Set<Integer> setB){
        return setA.equals(setB);
        //manually
//        if (set1.size() != set2.size()) {
//            return false;
//        }
//
//        for (int value : set1) {
//            if (!set2.contains(value)) {
//                return false;
//            }
//        }
//
//        return true;
    }
    public static void main(String[] args) {
        Set<Integer> set1 = new HashSet<>(Set.of(1, 2, 3));
        Set<Integer> set2 = new HashSet<>(Set.of(3, 2, 1));

        System.out.println(isEqual(set1, set2)); // true


    }
}
