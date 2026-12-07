public class Student {

    // static counter 
    static int studentCount = 0;

    // Properties
    String name;
    DateOfBirth dateOfBirth;   // composition: a Student HAS A DateOfBirth (replaces age)
    String email;
    String phoneNumber;
    String stage;
    String[] courses = new String[6];

    // constructor accepts all the properties as parameters 
    public Student(String name, DateOfBirth dateOfBirth, String email, String phoneNumber, String stage, String[] courseList) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.stage = stage;

        // copy the courses into array (6 max)
        for (int i = 0; i < courseList.length && i < 6; i++) {
            this.courses[i] = courseList[i];
        }

        // a new student add 1 to the counter
        studentCount++;
    }

    // static method - returns the total number of students created
    public static int getStudentCount() {
        return studentCount;
    }

    // static method displays the total number of students created
    public static void displayStudentCount() {
        System.out.println("Total students created: " + studentCount);
    }

    // prints all of the student's information
    public void printMe() {
        System.out.println("==============================");
        System.out.println("Name:          " + name);
        System.out.println("Date of Birth: " + dateOfBirth.getDate());
        System.out.println("Email:         " + email);
        System.out.println("Phone Number:  " + phoneNumber);
        System.out.println("Stage:         " + stage);
        System.out.println("Registered Courses:");

        int count = 0;
        for (int i = 0; i < courses.length; i++) {
            if (courses[i] != null) {
                count++;
                System.out.println("   " + count + ". " + courses[i]);
            }
        }

        if (count == 0) {
            System.out.println("   (no courses registered)");
        }

        System.out.println("Total Courses: " + count);
        System.out.println("==============================");
        System.out.println();
    }

    // main method
    public static void main(String[] args) {

        // course lists 
        String[] courses1 = {"Magic Theory", "Spell Casting"};
        String[] courses2 = {"Spider Anatomy", "Physics", "Biology"};
        String[] courses3 = {"Martial Arts", "Gymnastics", "Criminology", "Detective Work"};

        // create a DateOfBirth object for each student
        DateOfBirth dob1 = new DateOfBirth(7, 31, 2008);
        DateOfBirth dob2 = new DateOfBirth(8, 10, 2006);
        DateOfBirth dob3 = new DateOfBirth(4, 19, 2005);

        // create three student objects using constructor
        Student student1 = new Student("Harry Potter", dob1, "harry.potter@email.com", "260-555-1234", "Freshman", courses1);
        Student student2 = new Student("Peter Parker", dob2, "peter.parker@email.com", "260-555-5678", "Sophomore", courses2);
        Student student3 = new Student("Tim Drake", dob3, "tim.drake@email.com", "260-555-9999", "Junior", courses3);

        // print each student's information
        student1.printMe();
        student2.printMe();
        student3.printMe();

        // use the static methods called with the class name
        Student.displayStudentCount();
        System.out.println("getStudentCount() returned: " + Student.getStudentCount());
    }
}

class DateOfBirth {

    // Properties
    int month;
    int day;
    int year;

    // constructor accepts the month, day, and year
    public DateOfBirth(int month, int day, int year) {
        this.month = month;
        this.day = day;
        this.year = year;
    }

    // returns the date as a string
    public String getDate() {
        return month + "/" + day + "/" + year;
    }
}
