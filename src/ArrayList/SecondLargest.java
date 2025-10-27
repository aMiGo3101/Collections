package ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class SecondLargest {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        if (list.size() < 2) {
            System.out.println();
            return;
        }

        Collections.sort(list, Collections.reverseOrder());
        int secondLargest = list.get(1);
        System.out.println(secondLargest);
    }

}
