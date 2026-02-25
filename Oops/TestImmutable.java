package Oops;
final class Student {
    private final int id;
    private final String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

public class TestImmutable {
    public static void main(String[] args) {
        Student s = new Student(101, "Niwash");
        Student s1 = new Student(1011, "Niwash1");

        System.out.println(s.getId());
        System.out.println(s.getName());


         System.out.println(s1.getId());
        System.out.println(s1.getName());
    }
}

