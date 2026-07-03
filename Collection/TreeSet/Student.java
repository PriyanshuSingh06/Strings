public class Student {
    int id;
    int age;
    int rollNo;
    String Name;

    public Student(int id, int age, int rollNo, String Name) {
        this.id = id;
        this.age = age;
        this.rollNo = rollNo;
        this.Name = Name;   
    }

    @Override
    public String toString() {
        return "Student [id= " + id + ", age= " + age + ", rollNo= " + rollNo + ", Name= " + Name + "]";
    }
}