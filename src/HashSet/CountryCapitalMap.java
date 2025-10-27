package HashSet;

import java.util.HashMap;
import java.util.Map;

public class CountryCapitalMap {
    public static void main(String[] args) {
        HashMap<String, String> country = new HashMap<>();
        country.put("Canada", "Ottawa");
        country.put("Brazil", "Brasília");
        country.put("Australia", "Canberra");
        country.put("Egypt", "Cairo");
        country.put("South Korea", "Seoul");

        System.out.println(country);
        for (Map.Entry<String, String> entry : country.entrySet()) {
            System.out.println(entry.getKey() + "- " + entry.getValue());
        }
    }
}
