package Collections.ListInterface;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RemoveDuplicates {
    public static List<Integer> removeDuplicates(List<Integer> list){
        Iterator<Integer>it=list.iterator();
        List<Integer>dups=new ArrayList<>();
        while(it.hasNext()){
            int val=it.next();
            if(!dups.contains(val)){
                dups.add(val);
            }
        }
        return dups;
        //or using LinkedHashSet
        //return new ArrayList<>(new LinkedHashSet<>(list));
    }
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(3, 1, 2, 2, 3, 4));
        System.out.println(removeDuplicates(list));

    }
}
