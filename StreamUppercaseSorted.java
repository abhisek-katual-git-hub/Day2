import java.util.List;

public class StreamUppercaseSorted {

    public static void main(String[] args) {
        List<String> words = List.of("apple", "banana", "apple", "cherry");

        words.parallelStream()
             .distinct()
             .map(String::toUpperCase)
             .sorted()
             .forEach(System.out::println);
    }
}
