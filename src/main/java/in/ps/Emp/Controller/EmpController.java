package in.ps.Emp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import in.ps.Emp.EmpService.EmpService;
import in.ps.Emp.Entity.Employee;

@Controller
@RequestMapping("/employee123")//base path
public class EmpController {
	
	@Autowired
	private EmpService service;
	
	//1 register page and register + get
	
	@GetMapping("/register")
	public String showForm() {
		return "EmployeeRegister";
	}
	
	@PostMapping("/save") //read from data save + post
	public String readForm(@ModelAttribute Employee employee, Model model) {
//		System.out.println("Object -== "+employee);
		Integer id=service.saveEmpl(employee);
		String message="Employee "+id +" created";
		model.addAttribute("message",message);
		return "EmployeeRegister";
	}
	
	@GetMapping("/all")
	public String getAll(Model model) {
		List<Employee> list= service.getAllEmployee();
		model.addAttribute("list",list);
		return "Employee";
	}
	
	@GetMapping("/edit/{id}")//place holder
	public String showData(@PathVariable Integer id,//take a value from url and @ewquestparam integer id
			Model model) {
		System.out.println("edit method");
		Employee emp=service.getOneEmp(id);
		model.addAttribute("emp",emp);
		return "EmployeeEdit";
	}
	
	@PostMapping("/update")
	public String update(@ModelAttribute Employee employee) {
		service.updateEmployee(employee);
		return "redirect:all"; //after update go to all method or call another url
		
	}
	
	@GetMapping("/delete/{id}")
	public String deleteEmployee(@PathVariable Integer id, Model model)
	{
		service.deleteEmployee(id);
		return "redirect:/employee/all";
	}
	
	
}
