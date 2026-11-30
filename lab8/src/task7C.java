import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class task7C {
    public static void main(String[] args) {
        String fileName = "report_2026_final.docx";
        String mask = "report_????_*.doc?";

        String regex1 = mask.replaceAll("([.+^${}()|\\[\\]\\\\])", "\\\\$1")
                .replace("?", ".")
                .replace("*", ".*");
        boolean res1 = fileName.matches(regex1);
        System.out.println("string match: " + res1);

        String regex2 = mask.chars()
                .mapToObj(c -> switch (c) {
                    case '*' -> ".*";
                    case '?' -> ".";
                    default -> Pattern.quote(String.valueOf((char) c));
                })
                .collect(Collectors.joining());
        boolean res2 = Pattern.compile(regex2).matcher(fileName).matches();
        System.out.println("stream match: " + res2);
    }
}
