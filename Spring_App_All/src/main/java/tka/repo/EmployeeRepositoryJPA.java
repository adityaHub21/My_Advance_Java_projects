package tka.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tka.entity.Employee;

@Repository
public interface EmployeeRepositoryJPA extends JpaRepository<Employee, Long> {

}
