package stringBuilder;

public class CountVowels {
  public static void main(String[] args) {
    String input = "Automation";
    String vowels = "aeiouAEIOU";

    StringBuilder foundVowels = new StringBuilder();
    int count = 0;

    for (char ch : input.toCharArray()) {
      if (vowels.indexOf(ch) != -1) {
        foundVowels.append(ch);
        count++;
      }
    }

    System.out.println("Vowel Count: " + count);
    System.out.println("Vowels: " + foundVowels);
  }
}
