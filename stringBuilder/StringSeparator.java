package stringBuilder;
public class StringSeparator {
  public static void main(String[] args) {

    String input = "Java123@#Automation!2026";
    StringBuilder letters = new StringBuilder();
    StringBuilder numbers = new StringBuilder();
    StringBuilder specialChars = new StringBuilder();

    for (char ch : input.toCharArray()) {

        if (Character.isLetter(ch)) {
            letters.append(ch);
        } 
        else if (Character.isDigit(ch)) {
            numbers.append(ch);
        } 
        else {
            specialChars.append(ch);
        }
    }

    System.out.println("Original String: " + input);
    System.out.println("Letters Only: " + letters);
    System.out.println("Numbers Only: " + numbers);
    System.out.println("Special Characters Only: " + specialChars);
}
}
/* 
String input = "Automation";
StringBuilder sb = new StringBuilder(input);
sb.reverse();
System.out.println(sb.toString());
        */