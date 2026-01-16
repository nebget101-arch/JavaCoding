package stringBuilder;

public class CharacterCount {
  public static void main(String[] args) {

    String input = "aabbcc";
    StringBuilder output = new StringBuilder();

    for (int i = 0; i < input.length(); i++) {
      int count = 0;

      for (int j = 0; j < input.length(); j++) {
        if (input.charAt(i) == input.charAt(j)) {
          count++;
        }
      }

      if (output.indexOf(input.charAt(i) + "") == -1) {
        output.append(input.charAt(i)).append(count);

      }

    }
    System.out.println(output);

  }
}
