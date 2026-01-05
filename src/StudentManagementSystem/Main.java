package StudentManagementSystem;

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Ram", 20);
        Student s2 = new Student("Shyam", 22);

        System.out.println("Student 1 Name: " + s1.getName());
        System.out.println("Student 1 Age: " + s1.getAge());

        System.out.println("Student 2 Name: " + s2.getName());
        System.out.println("Student 2 Age: " + s2.getAge());

        int[] grades = {80, 70, 90};
        double avg = GradeCalculator.calculateAverage(grades);

        System.out.println("Average Grade: " + avg);
    }
}

