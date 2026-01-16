package collections;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FirstUniqueCharacter {
  public static void main(String[] args) {
        List<String> input = Arrays.asList("apple", "orange", "grape");

        Map<Character, Integer> freqMap = new LinkedHashMap<>();

        // Count frequency
        for (String word : input) {
            for (char c : word.toCharArray()) {
                freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
            }
        }

        // Find first unique character
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println(entry.getKey()); // l
                return;
            }
        }

        System.out.println("No unique character found");
    }
}
