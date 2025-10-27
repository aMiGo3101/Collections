package HashSet;

import java.util.HashSet;

public class CheckHashSet {
    public static void main(String[] args) {
        HashSet<Integer> number = new HashSet<>();
        number.add(1);
        number.add(2);
        number.add(3);
        number.add(4);

        int check = 3;

        if (number.contains(check)) {
            System.out.println(check);
        }else{
            System.out.println("error");
        }

    }
}
