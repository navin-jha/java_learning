// package Array_list;

import java.util.LinkedList;
import java.util.*;

public class list {
    public static void main(String[] args){
        LinkedList<Integer> t1= new LinkedList<>();
        t1.add(5);
        t1.add(4);
        // linkList<Integer> t2= new linkList<>();
        // t2.add(100);
        // t2.add(500);
        // t1.addAll(1,t2);
        System.out.println(t1.contains(4));
        System.out.println(t1.indexOf(50));
        System.out.println(t1.lastIndexOf(4));
        System.out.println(t1.set(1,23));
        System.out.println(t1.lastIndexOf(23));
        System.out.println(t1.subList(1,23));
        
        // for(int i= 0; i<t1.size();i++){
        //     System.out.println(t1.contains(5));
        // }
    }
}
