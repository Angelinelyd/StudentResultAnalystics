import java.util.*;
import java.util.stream.Collectors;

public class StudentResultAnalytics {

    public static void main(String[] args) {

        // Store students in List
        List<Student> students = Arrays.asList(
                new Student(101, "Anu", "Java", 82, true),
                new Student(102, "Bala", "Java", 45, false),
                new Student(103, "Charan", "Python", 91, true),
                new Student(104, "Divya", "Java", 67, true),
                new Student(105, "Esha", "Python", 38, false),
                new Student(106, "Farhan", "DevOps", 74, true),
                new Student(107, "Gokul", "DevOps", 88, true),
                new Student(108, "Hari", "Java", 53, true),
                new Student(109, "Isha", "Python", 79, true),
                new Student(110, "John", "DevOps", 62, true),
                new Student(111, "Kavya", "Java", 95, true),
                new Student(112, "Lokesh", "Python", 49, false)
        );

        // Unique Courses
        Set<String> uniqueCourses = students.stream()
                .map(Student::getCourse)
                .collect(Collectors.toSet());

        System.out.println("Unique Courses:");
        System.out.println(uniqueCourses);

        // Passed Students
        List<Student> passedStudents = students.stream()
                .filter(Student::isPassed)
                .collect(Collectors.toList());

        System.out.println("\nPassed Students:");
        passedStudents.forEach(System.out::println);

        // Average Marks
        double averageMarks = passedStudents.stream()
                .mapToInt(Student::getMarks)
                .average()
                .orElse(0);

        System.out.println("\nAverage Marks: " + averageMarks);

        // Highest Scorer
        Optional<Student> topper = students.stream()
                .max(Comparator.comparing(Student::getMarks));

        topper.ifPresent(student ->
                System.out.println("\nTopper: " +
                        student.getStudentName() +
                        " - " + student.getMarks()));

        // Students with Marks >= 75
        StudentFilter highScoreFilter = s -> s.getMarks() >= 75;

        System.out.println("\nStudents with Marks >= 75:");
        students.stream()
                .filter(highScoreFilter::filter)
                .forEach(System.out::println);

        // Course-wise Total Marks
        Map<String, Integer> courseWiseMarks = students.stream()
                .collect(Collectors.groupingBy(
                        Student::getCourse,
                        Collectors.summingInt(Student::getMarks)
                ));

        System.out.println("\nCourse-wise Total Marks:");
        courseWiseMarks.forEach((course, total) ->
                System.out.println(course + " -> " + total));
    }
}