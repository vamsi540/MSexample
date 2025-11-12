package MapStructexample.MSexample.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import MapStructexample.MSexample.DTO.EmployeeDTO;
import MapStructexample.MSexample.Entity.Employee;
import MapStructexample.MSexample.Mapper.EmployeePopulator;
import MapStructexample.MSexample.Reposistory.EmployeeReposistory;

@Service
public class EmployeeServiceimpl {

	@Autowired
	EmployeeReposistory emprepo;

	public Employee saveEmployee(EmployeeDTO employeedto) {
		// code to convert dto to entity
		Employee emp = EmployeePopulator.INSTANCE.populateEmployee(employeedto);
		return emprepo.save(emp);
	}

}
