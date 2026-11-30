import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class task7 {
    public static void main(String[] args) {
        String text = "hello, world! 123 java-stream_test.";

        String res1 = text.replaceAll("[^\\p{L}]+", " ").trim();
        System.out.println("string result: " + res1);

        String res2 = Pattern.compile("\\p{L}+")
                .matcher(text)
                .results()
                .map(MatchResult::group)
                .collect(Collectors.joining(" "));
        System.out.println("stream result: " + res2);
    }
}
