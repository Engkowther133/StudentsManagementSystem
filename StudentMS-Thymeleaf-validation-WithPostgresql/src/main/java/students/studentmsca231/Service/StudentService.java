package students.studentmsca231.Service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import students.studentmsca231.Model.Address;
import students.studentmsca231.Model.Student;
import students.studentmsca231.Repository.StudentRepository;
import students.studentmsca231.dto.StudentRequest;
import students.studentmsca231.dto.StudentResponse;

import java.util.Collection;
import java.util.NoSuchElementException;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    //operations
    public StudentResponse getStudentById(Long id) {
        Student result = studentRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Student not found with id: " + id));
        return StudentResponse.from(result);
    }

    public Collection<StudentResponse> getAllStudents() {
        return StudentResponse.from(studentRepository.findAll());
    }

    @Transactional
    public StudentResponse createStudent(StudentRequest student) {
        //dto -> entity
        Address newAddress = new Address();
        newAddress.setStreet(student.getAddress().getStreet());
        newAddress.setCity(student.getAddress().getCity());

        Student newStudent = new Student();
        newStudent.setAddress(newAddress);
        newStudent.setName(student.getName());
        newStudent.setEmail(student.getEmail());
        newStudent.setPasscode("pending"); // real passcode needs the generated id
        newStudent.setCourses(student.getCourses());

        Student saved = studentRepository.save(newStudent);
        saved.setPasscode(saved.getId() + "just");

        return StudentResponse.from(saved);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    @Transactional
    public void updateStudent(StudentRequest request) {
        Student student = studentRepository.findById(request.getId())
                .orElseThrow(() -> new NoSuchElementException("Student not found with id: " + request.getId()));

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.getAddress().setCity(request.getAddress().getCity());
        student.getAddress().setStreet(request.getAddress().getStreet());
        student.setCourses(request.getCourses());
        // dirty checking flushes the changes at commit, no explicit save needed
    }
}
