package in.ps.Emp.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ps.Emp.EmpService.EmpService;
import in.ps.Emp.Entity.Employee;
import in.ps.Emp.Repository.EmpDao;

@Service
public class EmpServiceImpl implements EmpService {
	
	@Autowired
	private EmpDao repo;

	@Override
	public Integer saveEmpl(Employee emp) {
		
		return repo.save(emp).getEmpId();
	}

	@Override
	public List<Employee> getAllEmployee() {
		
		return repo.findAll();
	}

	@Override
	public Employee getOneEmp(Integer id) {
		
		return repo.findById(id).get();
	}

	@Override
	public void updateEmployee(Employee emp) {
		repo.save(emp);
	 
		
	}

	@Override
	public void deleteEmployee(Integer id) {
		repo.deleteById(id);
		
		
	}

}
