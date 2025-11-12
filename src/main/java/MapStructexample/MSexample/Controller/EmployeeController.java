package MapStructexample.MSexample.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import MapStructexample.MSexample.DTO.EmployeeDTO;
import MapStructexample.MSexample.Entity.Employee;
import MapStructexample.MSexample.Service.EmployeeServiceimpl;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

	@Autowired
	EmployeeServiceimpl employeeserviceimpl;

	@PostMapping("/add")
	public ResponseEntity<Employee> addEmployee(@RequestBody EmployeeDTO emplyee) {
		return new ResponseEntity<>(employeeserviceimpl.saveEmployee(emplyee), HttpStatus.CREATED);

	}
}
