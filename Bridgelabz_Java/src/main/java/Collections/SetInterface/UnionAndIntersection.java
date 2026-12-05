package Collections.SetInterface;

import java.util.HashSet;
import java.util.Set;

public class UnionAndIntersection {
    public static Set<Integer> union(Set<Integer>setA,Set<Integer>setB){
        setA.addAll(setB);
        return setA;
    }
    public static Set<Integer> intersection(Set<Integer>setA,Set<Integer>setB){
        setA.retainAll(setB);
        return setA;
    }

    public static void main(String[] args) {
        Set<Integer> set1 = new HashSet<>(Set.of(1, 2, 3));
        Set<Integer> set2 = new HashSet<>(Set.of(3, 4, 5));

        System.out.println("Union: " + union(set1, set2));
        System.out.println("Intersection: " + intersection(set1, set2));

    }
}
