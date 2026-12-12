class Student {
    public String name;
    public int age;
}

public class Exercise41 {
    public static void main(String[] args) {
        Student s = new Student();
        s.name = "Joel";
        s.age = 20;
        System.out.println("Name: " + s.name + ", Age: " + s.age);
    }
}
