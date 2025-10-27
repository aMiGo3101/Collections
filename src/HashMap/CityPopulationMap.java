package HashMap;

import java.util.HashMap;
import java.util.Map;

public class CityPopulationMap {
    public static void main(String[] args) {
        HashMap<String, Integer> cityPopulation = new HashMap<>();

        cityPopulation.put("New York", 8419600);
        cityPopulation.put("Los Angeles", 3980400);
        cityPopulation.put("Chicago", 2716000);
        cityPopulation.put("Houston", 2328000);

        System.out.println("City -> Population Map:");
        for (Map.Entry<String, Integer> entry : cityPopulation.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
