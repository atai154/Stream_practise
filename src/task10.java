import java.util.*;
import java.util.stream.*;

class Student2 {
    String name;
    String group;
    double gpa;

    Student2(String name, String group, double gpa){
        this.name = name;
        this.group = group;
        this.gpa = gpa;
    }
}

public class task10 {
    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student("John","A",3.4),
                new Student("Anna","A",3.8),
                new Student("Mike","B",3.6),
                new Student("Sara","B",3.9),
                new Student("Tom","A",3.7)
        );

        students.stream()
                .filter(s -> s.gpa > 3.5)
                .limit(3)
                .forEach(s -> System.out.println(s.name));
    }
}