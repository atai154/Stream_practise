import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    String group;
    double gpa;

    Student(String name, String group, double gpa){
        this.name = name;
        this.group = group;
        this.gpa = gpa;
    }
}

public class task8 {
    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student("John","A",3.4),
                new Student("Anna","A",3.8),
                new Student("Mike","B",3.2),
                new Student("Sara","B",3.9)
        );

        Map<String,List<Student>> grouped =
                students.stream().collect(Collectors.groupingBy(s -> s.group));

        System.out.println(grouped);
    }
}