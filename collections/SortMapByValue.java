package collections;
import java.util.*;
public class SortMapByValue {
  public static void main(String[] args) {
    Map<String, Integer> map = new HashMap<>();
    map.put("A", 5);
    map.put("B", 1);
    map.put("C", 3);

    List<Map.Entry<String, Integer>> entries = new ArrayList<>(map.entrySet());
    entries.sort(Map.Entry.comparingByValue());

    Map<String, Integer> sorted = new LinkedHashMap<>();
    for (Map.Entry<String, Integer> e : entries) {
        sorted.put(e.getKey(), e.getValue());
    }

    System.out.println(sorted); // {B=1, C=3, A=5}
}
}
