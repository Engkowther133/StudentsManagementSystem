package students.studentmsca231.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import students.studentmsca231.Model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
