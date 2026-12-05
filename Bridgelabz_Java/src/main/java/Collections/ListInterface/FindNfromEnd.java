package Collections.ListInterface;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class FindNfromEnd {
    public static int findElement(LinkedList<Integer>list,int position){
        if(position>list.size()||position<0){
            return -1;
        }
        ListIterator<Integer> itr= list.listIterator(list.size());
        // or Iterator<Integer> itr = list.descendingIterator();
        int val=0,counter=0;
        while(itr.hasPrevious()){
            counter++;
            val=itr.previous();
            System.out.println(val);
            if(counter==position){
                return val;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>(List.of(10, 20, 30, 40, 50));
        int position = 2;
        System.out.println("Element: " + findElement(list, position));

    }
}
