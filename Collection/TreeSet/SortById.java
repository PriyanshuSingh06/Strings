import java.util.Comparator;

public class SortById implements Comparator<Student> {
  
	
    @Override
    public int compare(Student x, Student y) {
        return Integer.compare(x.id, y.id);
    }
}