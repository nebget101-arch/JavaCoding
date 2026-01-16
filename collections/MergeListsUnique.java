package collections;
import java.util.*;
public class MergeListsUnique {
  public static void main(String[] args) {
    List<Integer> a = Arrays.asList(1, 2, 3);
    List<Integer> b = Arrays.asList(3, 4, 5);

    Set<Integer> merged = new LinkedHashSet<>();
    merged.addAll(a);
    merged.addAll(b);

    System.out.println(new ArrayList<>(merged)); // [1, 2, 3, 4, 5]
}
}
