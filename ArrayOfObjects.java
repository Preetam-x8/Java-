class Student {
    String name;
    int age;
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayStudentInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class ArrayOfObjects {
    public static void main(String[] args) {
        
        Student[] students = new Student[3];
        students[0] = new Student("Anju", 20);
        students[1] = new Student("Alice", 22);
        students[2] = new Student("Ram", 21);
        for (int i = 0; i < students.length; i++) {
            students[i].displayStudentInfo();
        }
    }
}
