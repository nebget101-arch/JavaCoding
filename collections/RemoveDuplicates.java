package collections;

import java.util.*;

public class RemoveDuplicates {
  public static void main(String[] args) {
    List<Integer> nums = Arrays.asList(3, 1, 3, 2, 1, 4);

    // LinkedHashSet keeps insertion order
    Set<Integer> set = new LinkedHashSet<>(nums);

    List<Integer> result = new ArrayList<>(set);
    System.out.println(result); // [3, 1, 2, 4]

    // Key concept: LinkedHashSet = no duplicates + preserves order.
}
}
