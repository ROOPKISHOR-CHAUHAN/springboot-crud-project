package in.strikes.CrudSpringBootDemo.repository;

import in.strikes.CrudSpringBootDemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {

    List<Student> findByDeletedIsFalse();

//    Optional<Student> findByIdAndIsDeletedFalse(Long id);

    Optional<Student> findByIdAndDeletedIsFalse(Long id);
}
