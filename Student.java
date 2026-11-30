public class Student {

    // Properties 
    String name;
    int age;
    String email;
    String phoneNumber;
    String stage;
    String[] courses = new String[6]; 

    // constructor accepts all the properties as parameters
    public Student(String name, int age, String email, String phoneNumber, String stage, String[] courseList) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.stage = stage;

        // copy the courses into array (6 max)
        for (int i = 0; i < courseList.length && i < 6; i++) {
            this.courses[i] = courseList[i];
        }
    }

    // pints all of the student's information
    public void printMe() {
        System.out.println("==============================");
        System.out.println("Name:         " + name);
        System.out.println("Age:          " + age);
        System.out.println("Email:        " + email);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Stage:        " + stage);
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

        // create three student objects using constructor
        Student student1 = new Student("Harry Potter", 18, "harry.potter@email.com", "260-555-1234", "Freshman", courses1);
        Student student2 = new Student("Peter Parker", 20, "peter.parker@email.com", "260-555-5678", "Sophomore", courses2);
        Student student3 = new Student("Tim Drake", 21, "tim.drake@email.com", "260-555-9999", "Junior", courses3);

        // print each student's information
        student1.printMe();
        student2.printMe();
        student3.printMe();
    }
}
