
import java.util.Comparator;

public class SortByAge implements Comparator<Student> {
    @Override
    public int compare(Student x, Student y) {
        return Integer.compare(x.age, y.age);
    }
}
