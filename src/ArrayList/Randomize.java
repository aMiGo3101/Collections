package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Randomize {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("A","B","C","D","E"));

        System.out.println(list);
        Collections.shuffle(list);
        System.out.println(list);
    }
}
