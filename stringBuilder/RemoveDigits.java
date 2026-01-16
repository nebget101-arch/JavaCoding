package stringBuilder;

public class RemoveDigits {
  public static void main(String[] args) {
    String input = "Test123Automation456";
        StringBuilder result = new StringBuilder();

        for (char ch : input.toCharArray()) {
            if (!Character.isDigit(ch)) {
                result.append(ch);
            }
        }

        System.out.println(result);
  }
}
