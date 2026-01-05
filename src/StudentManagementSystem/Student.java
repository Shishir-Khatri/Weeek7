package StudentManagementSystem;

public class Student {

    private String name;
    private int age;

    // constructor
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

