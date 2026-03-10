import java.util.*;

class Student1 {
    String name;
    String group;
    double gpa;

    Student1(String name, String group, double gpa){
        this.name = name;
        this.group = group;
        this.gpa = gpa;
    }
}

public class task9 {
    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student("John","A",3.4),
                new Student("Anna","A",3.8),
                new Student("Mike","B",3.2),
                new Student("Sara","B",3.9)
        );

        double avg = students.stream()
                .mapToDouble(s -> s.gpa)
                .average()
                .orElse(0);

        System.out.println("Average GPA: " + avg);
    }
}