package Collections.SetInterface;

import java.util.HashSet;
import java.util.Set;

public class SymmetricDifference {
    public static Set<Integer> symmetricDifference(Set<Integer>setA,Set<Integer>setB){
        for(Integer sets: setB){
            if(setA.contains(sets)){
                setA.remove(sets);
            }
            else {
                setA.add(sets);
            }
        }
        return setA;
        // or Union-Intersection
        //setA.addAll(setB);//(union)
        //setA.retainAll(setB);//(difference)
        //union.removeAll(setB);
    }
    public static void main(String[] args) {
        Set<Integer> setA = new HashSet<>(Set.of(1, 2, 3));
        Set<Integer> setB = new HashSet<>(Set.of(3, 4, 5));

        System.out.println(symmetricDifference(setA, setB));

    }
}
