import java.util.Comparator;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;

public class task17 {
    public static void main(String[] args) {
        String text = "abc 12345 def ---67890--- xyz 999999999";

        String[] parts = text.split("\\p{L}+");
        String res1 = "";
        for (String part : parts) {
            if (part.length() > res1.length()) {
                res1 = part;
            }
        }
        System.out.println("string result: " + res1);

        String res2 = Pattern.compile("[^\\p{L}]+")
                .matcher(text)
                .results()
                .map(MatchResult::group)
                .max(Comparator.comparingInt(String::length))
                .orElse("");
        System.out.println("stream result: " + res2);
    }
}
