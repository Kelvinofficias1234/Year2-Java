class EncapsulatedStudent {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        }
    }
}

public class Exercise47 {
    public static void main(String[] args) {
        EncapsulatedStudent s = new EncapsulatedStudent();
        s.setName("Joel");
        s.setAge(20);
        s.setAge(-5);
        System.out.println("Name: " + s.getName() + ", Age: " + s.getAge());
    }
}
