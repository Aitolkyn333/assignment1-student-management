public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Aisana", "001", "BDA");
        Student s2 = new Student("Alina", "002", "SE");
        Student s3 = new Student("Dana", "003", "BDA");
        Student s4 = new Student("Arman", "004", "CS");
        Student s5 = new Student("Asel", "005", "BDA");
        Student s6 = new Student("Amina", "006", "BDA");

        // Assign academic records
        s1.updateGPA(3.8);
        s1.addCredits(30);

        s2.updateGPA(3.2);
        s2.addCredits(25);

        s3.updateGPA(3.95);
        s3.addCredits(28);

        s4.updateGPA(2.7);
        s4.addCredits(35);

        s5.updateGPA(3.5);
        s5.addCredits(20);

        s6.updateGPA(3.6);
        s6.addCredits(32);

        Student[] arr = {s1, s2, s3, s4, s5, s6};

        System.out.println("===== STUDENT INFORMATION =====");

        for (Student s : arr) {
            System.out.println(s.toString());
            System.out.println("------------------------------");
        }

        Course c = new Course("Object-Oriented Programming",
                "Michael Anderson", arr.length);

        // Enroll students in the course
        for (int i = 0; i < arr.length; i++) {
            c.addStudent(arr[i], i);
        }

        System.out.println("\n===== COURSE INFORMATION =====");
        System.out.println(c.toString());

        System.out.println("\n===== COURSE STATISTICS =====");
        System.out.printf("Average GPA: %.2f%n", c.courseAverageGPA());

        Student max = c.highestCreditStudent();

        if (max != null) {
            System.out.println("Highest-credit student: " + max.getName());
            System.out.println("Credits: " + max.getCredits());
        }

        System.out.println("\n===== STUDENT ARRAY ANALYSIS =====");

        Student top = getTopStudent(arr);

        if (top != null) {
            System.out.println("Highest GPA student: " + top.getName());
            System.out.println("GPA: " + top.getGpa());
        }

        System.out.println("Honors students: " + countHonors(arr));
        System.out.println("Total credits: " + totalCredits(arr));
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = null;

        for (Student s : arr) {
            if (s != null) {
                if (top == null || s.getGpa() > top.getGpa()) {
                    top = s;
                }
            }
        }

        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;

        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }

        return count;
    }

    public static int totalCredits(Student[] arr) {
        int sum = 0;

        for (Student s : arr) {
            if (s != null) {
                sum += s.getCredits();
            }
        }

        return sum;
    }
}
