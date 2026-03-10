import java.util.*;
import java.util.stream.*;

public class task2 {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("java","code","student","book");

        List<String> upper = words.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(upper);
    }
}