package Student;

public class StudentImplement {
	public static void main(String[] args) {
		StudentConst s1 = new StudentConst();
		System.out.println(s1.id);
		System.out.println(s1.name);
		System.out.println(s1.percentage);
		
		StudentConst s2 = new StudentConst(101,"Priyanshu");
		System.out.println(s2.id);
		System.out.println(s2.name);
		System.out.println(s2.percentage);
		
		StudentConst s3 = new StudentConst(102,"Rohit",56.23);
		System.out.println(s3.id);
		System.out.println(s3.name);
		System.out.println(s3.percentage);
		
	}
}
