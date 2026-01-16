package collections;
import java.util.*;

public class FirstNonRepeatingChar {
  public static void main(String[] args) {
    String s = "swiss";

    Map<Character, Integer> count = new LinkedHashMap<>(); // preserves order
    for (char c : s.toCharArray()) {
        count.put(c, count.getOrDefault(c, 0) + 1);
    }

    for (Map.Entry<Character, Integer> entry : count.entrySet()) {
        if (entry.getValue() == 1) {
            System.out.println(entry.getKey()); // w
            return;
        }
    }

    System.out.println("None found");
}
}
