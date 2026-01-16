package stringBuilder;

public class Palindrome {
  public static void main(String[] args) {
    String input = "madama";
        StringBuilder sb = new StringBuilder(input);

        if (input.equals(sb.reverse().toString())) {
            System.out.println(input + " is Palindrome");
        } else {
            System.out.println(input + " is Not Palindrome");
        }
  }
}
