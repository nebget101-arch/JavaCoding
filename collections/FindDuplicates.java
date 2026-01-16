package collections;

import java.util.*;

public class FindDuplicates {
  /**
 * @param args
 */
public static void main(String[] args) {
    int[] arr = {1, 2, 3, 2, 4, 1, 5};

        // 'seen' stores values we've encountered so far (fast lookup, no duplicates)
        Set<Integer> seen = new HashSet<>();
        // 'duplicates' collects values that appear more than once
        Set<Integer> duplicates = new HashSet<>();

    for (int n : arr) {
        if (!seen.add(n)) {
            duplicates.add(n);
        }
    }

    System.out.println(duplicates); // [1, 2]
}
}
