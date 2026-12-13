public class Course {


    private String courseName;
    private String instructor;
    private Student[] students;


    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;

        if (size > 0) {
            students = new Student[size];
        } else {
            System.out.println("Invalid array size");
            students = new Student[0];
        }
    }


    public void addStudent(Student s, int index) {
        if (index < 0 || index >= students.length || s == null) {
            System.out.println("Invalid student or index");
        } else {
            students[index] = s;
        }
    }


    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;

        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return sum / count;
    }


    public Student highestCreditStudent() {
        Student max = null;

        for (Student s : students) {
            if (s != null) {
                if (max == null || s.getCredits() > max.getCredits()) {
                    max = s;
                }
            }
        }

        return max;
    }


    @Override
    public String toString() {
        int count = 0;

        for (Student s : students) {
            if (s != null) {
                count++;
            }
        }

        return "Course: " + courseName +
                "\nInstructor: " + instructor +
                "\nEnrolled students: " + count +
                "\nAverage GPA: " + courseAverageGPA();
    }
}
