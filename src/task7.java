import java.util.*;
import java.util.stream.*;

public class task7 {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("Java","Python","C++","Go");

        String result = words.stream()
                .collect(Collectors.joining(", "));

        System.out.println(result);
    }
}