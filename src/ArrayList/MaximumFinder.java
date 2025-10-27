package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class MaximumFinder {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(5, 12, 7, 25, 3));

        System.out.println("list " + numbers);

        int max = numbers.get(0);
        for (int i = 1; i < numbers.size(); i++) {
            if (numbers.get(i) > max) {
                max = numbers.get(i);
            }
        }

        System.out.println("Max element " + max);
    }
}
