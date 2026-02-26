package in.ps.Emp.EmpService;

import java.util.List;

import in.ps.Emp.Entity.Employee;

public interface EmpService {
	
	Integer saveEmpl(Employee emp);
	
	List<Employee> getAllEmployee();
	
	Employee getOneEmp(Integer id);
	
	void updateEmployee(Employee emp);
	
	void deleteEmployee(Integer id);

}
