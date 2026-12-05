package Collections.ListInterface;

import java.util.*;


public class ReverseList {
    public static List<Integer> reverse(List<Integer>list){
        int start=0;
        int end= list.size()-1;
        while(start<end){
            int temp=list.get(start);
            list.set(start,list.get(end));
            list.set(end,temp);
            start++;
            end--;
        }
        return list;

    }
    //for O(n) time in linked list
    public static void reverseLinkedList(LinkedList<Integer>list){
        ListIterator<Integer>left=list.listIterator();
        ListIterator<Integer>right= list.listIterator(list.size());

        for(int i=0;i<list.size()/2;i++){
            int first= left.next();
            int last=right.previous();

            left.set(last);
            right.set(first);

        }

    }
    public static void main(String[] args) {
        List<Integer>list=new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        List<Integer>linkedList=new LinkedList<>(Arrays.asList(1, 2, 3, 4, 5));
        System.out.println(reverse(list));
        System.out.println(reverse(linkedList));

    }
}
