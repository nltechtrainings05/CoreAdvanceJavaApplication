package optionalintro;

import java.util.Optional;

public class StudentService {

    public Optional<Student> findStudent(int id){
        if(id==101) {
            return Optional.of(new Student("Kiran", 101));
        }
        return Optional.empty();
    }

    static void main() {
        StudentService studentService = new StudentService();
        Optional<Student> student = studentService.findStudent(105);
        if(student.isPresent()){
            System.out.println(student.get().getName());
        }else {
            System.out.println("No student found");
        }
    }
}
