package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class FindIntersection {
    public static void main(String[] args) {
        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(1,2,3,4,5));
        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(6,7,4,8,5));
        ArrayList<Integer> intersection = new ArrayList<>(list1);

        intersection.retainAll(list2);
        System.out.println("List 1 " + list1 );
        System.out.println("List 2 " + list2);
        System.out.println("Intersection " + intersection);
    }
}
