class Student {
    private String name;
    private int id;
    private double cgpa;

    public Student(String name, int id, double cgpa) {
        this.name = name;
        this.id = id;
        this.cgpa = cgpa;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getCgpa() {
        return cgpa;
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student("Roman", 1043, 2.875);

        System.out.println(s.getName());
        System.out.println(s.getId());
        System.out.println(s.getCgpa());
    }
}
