import java.util.TreeSet;

public class MainClass {
    public static void main(String[] args) {
        Student s1 = new Student(1, 20, 101, "Alice");
        Student s2 = new Student(2, 22, 102, "Bob");
        Student s3 = new Student(3, 21, 103, "Charlie");

        TreeSet<Student> t = new TreeSet<>(new SortByAge());
        t.add(s1);
        t.add(s2);
        t.add(s3);

        for (Student student : t) {
            System.out.println(student);
        }
    }
}