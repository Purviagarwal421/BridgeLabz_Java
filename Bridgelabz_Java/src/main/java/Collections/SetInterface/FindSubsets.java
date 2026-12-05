package Collections.SetInterface;

import java.util.Set;
import java.util.HashSet;

public class FindSubsets {

    public static boolean findSubsets(Set<Integer> setA,
                                      Set<Integer> setB) {
        return setB.containsAll(setA)
                || setA.containsAll(setB);
    }

    public static void main(String[] args) {

        Set<Integer> setA = new HashSet<>(
                Set.of(1, 2, 3));

        Set<Integer> setB = new HashSet<>(
                Set.of(1, 2, 3, 4, 5));

        System.out.println(findSubsets(setA, setB));
    }
}