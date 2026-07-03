abstract class Person {

    private int personId;
    private String personName;
    private String phoneNumber;

    Person() {

        this.personId = 0;
        this.personName = "Unknown";
        this.phoneNumber = "Not Available";
    }

    Person(int personId,
           String personName,
           String phoneNumber) {

        this.personId = personId;
        this.personName = personName;
        this.phoneNumber = phoneNumber;
    }

    public int getPersonId() {

        return personId;
    }

    public void setPersonId(int personId) {

        this.personId = personId;
    }

    public String getPersonName() {

        return personName;
    }

    public void setPersonName(String personName) {

        this.personName = personName;
    }

    public String getPhoneNumber() {

        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {

        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {

        return "\nStudent ID      : " + personId +
               "\nStudent Name    : " + personName +
               "\nPhone Number    : " + phoneNumber;
    }
}

class InvalidRoomException extends Exception {

    InvalidRoomException(String msg) {

        super(msg);
    }
}

class Student extends Person {

    private String courseName;
    private int semester;
    private String hostelRequired;

    Student() {

        this(0, "Unknown", "NA",
             "Degree", 1, "NO");
    }

    Student(int personId,
            String personName) {

        this(personId,
             personName,
             "NA",
             "Degree",
             1,
             "NO");
    }

    Student(int personId,
            String personName,
            String phoneNumber,
            String courseName,
            int semester,
            String hostelRequired) {

        super(personId, personName, phoneNumber);

        this.courseName = courseName;
        this.semester = semester;
        this.hostelRequired = hostelRequired;
    }

    public String getCourseName() {

        return courseName;
    }

    public void setCourseName(String courseName) {

        this.courseName = courseName;
    }

    public int getSemester() {

        return semester;
    }

    public void setSemester(int semester) {

        this.semester = semester;
    }

    public String getHostelRequired() {

        return hostelRequired;
    }

    public void setHostelRequired(String hostelRequired) {

        this.hostelRequired = hostelRequired;
    }

    int calculateMessFee() {

        if (courseName.equalsIgnoreCase("Engineering")) {

            return 3500;
        }
        else if (courseName.equalsIgnoreCase("MBA")) {

            return 3000;
        }
        else {

            return 2500;
        }
    }

    @Override
    public String toString() {

        return super.toString() +

               "\nCourse Name     : " + courseName +
               "\nSemester        : " + semester +
               "\nHostel Required : " +
               hostelRequired;
    }
}

class HostelStudent extends Student {

    private String roomType;
    private int roomNumber;
    private int numberOfMonths;

    HostelStudent() {

        this(0, "Unknown", "NA",
             "Degree", 1, "NO",
             "Shared", 0, 0);
    }

    HostelStudent(int personId,
                  String personName,
                  String phoneNumber,
                  String courseName,
                  int semester,
                  String hostelRequired,
                  String roomType,
                  int roomNumber,
                  int numberOfMonths) {

        super(personId,
              personName,
              phoneNumber,
              courseName,
              semester,
              hostelRequired);

        this.roomType = roomType;
        this.roomNumber = roomNumber;
        this.numberOfMonths = numberOfMonths;
    }

    int calculateHostelFee()
            throws InvalidRoomException {

        int rent;

        roomType = roomType.trim()
                           .toUpperCase();

        if (roomNumber <= 0) {

            throw new InvalidRoomException(
                    "Invalid hostel room details entered");
        }

        if (roomType.equals("AC")) {

            rent = 6000;
        }
        else if (roomType.equals("NON-AC")) {

            rent = 4000;
        }
        else if (roomType.equals("SHARED")) {

            rent = 2500;
        }
        else {

            throw new InvalidRoomException(
                    "Invalid hostel room details entered");
        }

        return (rent * numberOfMonths)
                + calculateMessFee();
    }

    @Override
    public String toString() {

        try {

            return super.toString() +

                   "\nRoom Type       : " + roomType +
                   "\nRoom Number     : " + roomNumber +
                   "\nMonths          : " +
                   numberOfMonths +
                   "\nTotal Hostel Fee: " +
                   calculateHostelFee();
        }
        catch (InvalidRoomException e) {

            return e.getMessage();
        }
    }
}

public class HostelCaseStudy {

    public static void main(String[] args) {

        try {

            String name1 =
                    "   Rahul Sharma   ";

            name1 = name1.trim();

            System.out.println(
                    "Length Of Name : "
                    + name1.length());

            System.out.println(
                    "Upper Case Name : "
                    + name1.toUpperCase());

            System.out.println(
                    "Lower Case Name : "
                    + name1.toLowerCase());

            String course =
                    "Engineering";

            System.out.println(
                    "Contains Engineering : "
                    + course.contains(
                            "Engineering"));

            String hostelBlock =
                    "BLOCK-A205";

            System.out.println(
                    "Block Code : "
                    + hostelBlock.substring(0, 7));

            System.out.println(
                    "Hostel Required : "
                    + "yes".equalsIgnoreCase(
                            "YES"));

            HostelStudent hs1 =
                    new HostelStudent(
                            101,
                            name1,
                            "9876543210",
                            "Engineering",
                            Integer.parseInt("4"),
                            "YES",
                            "AC",
                            Integer.parseInt("205"),
                            Integer.parseInt("6"));

            HostelStudent hs2 =
                    new HostelStudent(
                            102,
                            "Ananya Rao",
                            "9988776655",
                            "MBA",
                            2,
                            "YES",
                            "Shared",
                            108,
                            5);

            HostelStudent hs3 =
                    new HostelStudent(
                            103,
                            "Kiran",
                            "9999999999",
                            "Degree",
                            1,
                            "YES",
                            "Luxury",
                            -10,
                            4);

            System.out.println(hs1);

            System.out.println(hs2);


            System.out.println(hs3);

            Student s1 =
                    new Student(
                            101,
                            "Rahul Sharma",
                            "9876543210",
                            "Engineering",
                            4,
                            "YES");

            Student s2 =
                    new Student(
                            101,
                            "Rahul Sharma",
                            "9876543210",
                            "Engineering",
                            4,
                            "YES");

            if (s1.equals(s2)) {

                System.out.println(
                        "\nBoth students are same");
            }
        }

        catch (NumberFormatException e) {

            System.out.println(
                    "Invalid numeric input");
        }

        catch (NullPointerException e) {

            System.out.println(
                    "Null value encountered");
        }

        catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }

        finally {

            System.out.println(
                    "\nProgram executed successfully");
        }
    }
}