package Full.Stack.project.ems_backend.repository;

import Full.Stack.project.ems_backend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {


}
