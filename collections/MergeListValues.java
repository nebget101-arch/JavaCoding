package collections;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class MergeListValues {
  public static void main(String[] args) {

        // Step 1: Input map
        Map<String, String> input = new LinkedHashMap<>();

        input.put("Solomon_1", "Java");
        input.put("Bharathi_1", "Java");
        input.put("Rajesh_1", "Java");
        input.put("Aruna_1", "Java");

        input.put("Solomon_2", "Selenium");
        input.put("Bharathi_2", "Selenium");

        input.put("Solomon_3", "SQL");
        input.put("Rajesh_3", "SQL");
        input.put("Aruna_3", "SQL");

        input.put("Bharathi_4", "API");

        // Step 2: Result map (Name -> Set of Skills)
        Map<String, Set<String>> temp = new LinkedHashMap<>();

        for (Map.Entry<String, String> entry : input.entrySet()) {

            // Extract name before underscore
            String name = entry.getKey().split("_")[0];
            String skill = entry.getValue();

            temp
                .computeIfAbsent(name, k -> new LinkedHashSet<>())
                .add(skill);
        }

        // Step 3: Final output map (Name -> Joined Skills)
        Map<String, String> output = new LinkedHashMap<>();

        for (Map.Entry<String, Set<String>> entry : temp.entrySet()) {
            output.put(entry.getKey(), String.join("_", entry.getValue()));
        }

        // Step 4: Print result
        for (Map.Entry<String, String> entry : output.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
