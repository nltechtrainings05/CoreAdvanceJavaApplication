package equalsHashingContract;

public class MainStudent {
    static void main() {
        Student student1 = new Student(1, "John");
        Student student2 = new Student(1, "Akash");

        //System.out.println("student1 == student2: " + (student1 == student2));
        System.out.println("student1.equals(student2): " + student1.equals(student2));
        System.out.println("student1 hashcode " + student1.hashCode());
        System.out.println("student1 hashcode " + student1.hashCode());
    }
}
