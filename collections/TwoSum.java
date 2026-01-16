package collections;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TwoSum {
  public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(2, 7, 11, 15);
        int target = 9;

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.size(); i++) {
            int current = nums.get(i);
            int complement = target - current;

            if (map.containsKey(complement)) {
                System.out.println(Arrays.asList(complement, current));
                return;
            }

            map.put(current, i);
        }
    }
}
