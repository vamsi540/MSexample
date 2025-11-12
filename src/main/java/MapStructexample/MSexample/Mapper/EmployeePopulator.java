package MapStructexample.MSexample.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import MapStructexample.MSexample.DTO.EmployeeDTO;
import MapStructexample.MSexample.Entity.Employee;

@Mapper
public interface EmployeePopulator {
	EmployeePopulator INSTANCE = Mappers.getMapper(EmployeePopulator.class);

	Employee populateEmployee(EmployeeDTO empdto);
}
