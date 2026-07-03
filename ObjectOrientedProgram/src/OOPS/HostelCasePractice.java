import java.util.*;
class myexception extends Exception{
    myexception(String message){
        super(message);
    }
}

abstract class Person{
    private int personId;
    private String personName;
    private Long phoneNo;

    Person(){
        this.personId=0;
        this.personName="Unknown";
        this.phoneNo=0L;    

    }
    Person(int personId, String personName, Long phoneNo){
        this.personId=personId;
        this.personName=personName;
        this.phoneNo=phoneNo;
    }
    public int getPersonId(){
        return personId;
    }
    public void setPersonId(int personId){
        this.personId=personId;
    }
    public String getPersonName(){
        return personName;
    }
    public void setPersonName(String personName){
        this.personName=personName;
    } public Long getPhoneNo(){
        return phoneNo;
    }
    public void setPhoneNo(Long phoneNo){
        this.phoneNo=phoneNo;
    }
    @Override
    public String toString(){
        return "\nStudent ID :"+ personId +
               "\nStudent Name :"+ personName.trim().toUpperCase() +"\nStudent Name Length: "+ personName.length() +"\nStudent Name :"+ personName.trim().toLowerCase()+
               "\nPhone Number :"+ phoneNo;
    }
}  

    class Student extends Person{
        private String courseName;
        private int Semester;
        private String hostelRequired;

        
        Student(int personId, String personName, Long phoneNo, String courseName, int Semester, String hostelRequired){
            super(personId, personName, phoneNo);
            this.courseName=courseName;
            this.Semester=Semester;
            this.hostelRequired=hostelRequired;
           
        }
        public String getcourseName(){
            return courseName;
        }
        public void  setCourseName(String courseName){
            this.courseName=courseName;
        }
        public int getSemester(){
            return Semester;
        }public void setSemester(int Semester){
            this.Semester=Semester;
        }public String getHostelRequired(){
            return hostelRequired;
        }
        public void setHostelRequired(String hostelRequired){
            this.hostelRequired=hostelRequired;
        }
        @Override
        public String toString(){
            return super.toString()+
                   "\nCourse Name :"+ courseName +
                   "\nSemester :"+ Semester +
                   "\nHostel Required :"+ hostelRequired;
        }
}
    class HostelStudents extends Student{
        private String roomType;
        private int roomNo;
        private int NoofMonths;

        HostelStudents(int personId, String personName, Long phoneNo, String courseName, int Semester, String hostelRequired, String roomType,int roomNo, int NoofMonths){
            super(personId, personName, phoneNo, courseName, Semester, hostelRequired);
            this.roomType=roomType;
            this.roomNo=roomNo;
            this.NoofMonths=NoofMonths;

        }
        public String getRoomType(){
            return roomType;
        }
        public void setRoomType(String roomType){
            this.roomType=roomType;
        }
        public int getRoomNo(){
            return roomNo;
        }public void setRoomNo(int roomNo){
            this.roomNo=roomNo;
        }  public int getNoofMonths(){
            return NoofMonths;  
        }public void setNoofMonths(int NoofMonths){
            this.NoofMonths=NoofMonths;
        }
        public int CalculateHostelFee(){
            int hostelFee=0;
            if(roomType.equalsIgnoreCase("AC")){
                hostelFee=6000;
            }else if(roomType.equalsIgnoreCase("NON-AC")){
                hostelFee=4000;
            }else if(roomType.equalsIgnoreCase("SHARED")){
                hostelFee=2500;
            }
            return hostelFee*NoofMonths;
        }
         public int calculateMessfee(){
            int messFee=0;
            if(getcourseName().equalsIgnoreCase("Engineering")){
                messFee=3500;
            }else if(getcourseName().equalsIgnoreCase("MBA")){
                messFee=3000;
            }else if(getcourseName().equalsIgnoreCase("Degree")){
                messFee=2500;
            }
            return messFee*NoofMonths;
        }
       
        @Override
        public String toString(){
            return super.toString()+
                   "\nRoom Type :"+ roomType + "\nRoom No :"+ roomNo + 
                    "\nNo of Months :"+ NoofMonths;
        }
}


public class HostelCasePractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("____________________Enter Student Details :___________________");  
        System.out.print("Enter Student ID :");
        int id = sc.nextInt();  
        sc.nextLine();
        System.out.print("Enter Student Name :");
        String name = sc.nextLine();
        System.out.print("Enter Phone Number :");
        Long phoneNo = sc.nextLong();
        sc.nextLine();      
        System.out.print("Enter Course Name :");
        String courseName = sc.nextLine();
        System.out.print("Enter Semester :");
        int semester = sc.nextInt();
        sc.nextLine();
        System.out.print("Hostel Required (Yes/No) :");
        String hostelRequired = sc.nextLine();
        if(hostelRequired.equalsIgnoreCase("Yes")) {

    System.out.print("Enter Room Type (AC/Non-AC/Shared) :");
    String roomType = sc.nextLine();
    int roomNo=0;
    try {
        
        System.out.print("Enter Room Number :");  
        roomNo = sc.nextInt();
        if(roomNo<=0){
            throw new myexception("Room number must be positive.");
        }else if(roomNo<=10){
            throw new myexception("Room number Can't be in single digit.");
        }
        } catch (myexception e) {
            System.out.println("Invalid Room No" + e.getMessage());
        }finally{
            System.out.println("______Try Catch Block Executed______");
        }
    

    System.out.print("Enter Number of Months :");
    int NoofMonths = sc.nextInt();
    sc.nextLine();


    HostelStudents hs =new HostelStudents(id,name,phoneNo,courseName,semester,hostelRequired,roomType,roomNo,NoofMonths);
    System.out.println("\nHostel Student Details :");
    System.out.println(hs);
        System.out.println("\nHostel Fee : " + hs.CalculateHostelFee());
        System.out.println("Mess Fee   : " + hs.calculateMessfee());

} else {


    Student s = new Student(id,name,phoneNo,courseName,semester,hostelRequired);


        System.out.println("\nStudent Details :");
        System.out.println(s);
    

    }
}
}
