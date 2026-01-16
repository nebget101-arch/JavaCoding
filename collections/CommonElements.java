package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CommonElements {
  public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(1,2,3,4,5);
        List<Integer> list2 = Arrays.asList(3,4,5,6,7);

        Set<Integer> set = new HashSet<>(list1);
        List<Integer> common = new ArrayList<>();

        for (Integer num : list2) {
            if (set.contains(num)) {
                common.add(num);
            }
        }

        System.out.println(common); // [3, 4, 5]
    }
}
