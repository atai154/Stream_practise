import java.util.*;
import java.util.stream.*;

public class task4 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5,2,9,1,7);

        List<Integer> sorted = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println(sorted);
    }
}