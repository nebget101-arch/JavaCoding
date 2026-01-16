package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupByFrequesncy {
  public static void main(String[] args) {
        List<Integer> input = Arrays.asList(1, 1, 1, 2, 2, 3);

        // Step 1: Count frequency
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (Integer num : input) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        // Step 2: Group by frequency
        Map<Integer, List<Integer>> result = new HashMap<>();
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            int element = entry.getKey();
            int freq = entry.getValue();

            result.computeIfAbsent(freq, k -> new ArrayList<>())
                  .add(element);
        }

        System.out.println(result); // {1=[3], 2=[2], 3=[1]}
    }
}
