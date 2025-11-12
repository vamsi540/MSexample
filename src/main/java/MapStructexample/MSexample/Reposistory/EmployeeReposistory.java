package MapStructexample.MSexample.Reposistory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import MapStructexample.MSexample.Entity.Employee;

@Repository
public interface EmployeeReposistory extends JpaRepository<Employee, Integer> {

}
