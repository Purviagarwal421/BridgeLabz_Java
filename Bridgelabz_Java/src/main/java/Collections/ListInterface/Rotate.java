package Collections.ListInterface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Rotate {
    public static  void rotate(List<Integer> list,int positions){
        int rotate=Math.floorMod(positions,list.size());
        for(int i=0;i<rotate;i++){
            list.addLast(list.removeFirst());
        }

    }
    public static void main(String[] args) {
        List<Integer> arrayList =
                new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));

        List<Integer> linkedList =
                new LinkedList<>(Arrays.asList(10, 20, 30, 40, 50));
        rotate(arrayList, 2);
        rotate(linkedList, 2);

        System.out.println(arrayList);
        System.out.println(linkedList);

    }
}
