package ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class KthSmallest {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        int k = 2;
        if (k < 1 || k > list.size()) {
            System.out.println(list);
            return;
        }
        Collections.sort(list);
        int kthSmallest = list.get(k - 1);
        System.out.println(kthSmallest);
    }
}
