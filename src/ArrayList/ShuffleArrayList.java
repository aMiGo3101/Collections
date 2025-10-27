package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ShuffleArrayList {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("apple", "banan", "cherry", "peach"));
        System.out.println("Initial list " + list);

        Collections.shuffle(list);
        System.out.println("result " + list);

    }
}
