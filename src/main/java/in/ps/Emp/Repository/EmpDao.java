package in.ps.Emp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ps.Emp.Entity.Employee;

public interface EmpDao extends JpaRepository<Employee, Integer> {

}
