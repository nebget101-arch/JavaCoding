package collections;
import java.util.*;

public class WordFrequency {
  public static void main(String[] args) {
    String s = "java is fun and java is powerful";
    String[] words = s.split("\\s+");
    /* 
Splits the sentence into words based on spaces.
split() uses regular expressions
\\s+ means: \\s → any whitespace (space, tab, newline) + → one or more occurrences
*/
    Map<String, Integer> freq = new HashMap<>();

    for (String w : words) {
        freq.put(w, freq.getOrDefault(w, 0) + 1);
    }

    System.out.println(freq); // {powerful=1, java=2, and=1, is=2, fun=1}
}
}
