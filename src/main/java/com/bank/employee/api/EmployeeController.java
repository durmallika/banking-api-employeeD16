package com.bank.employee.api;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/v2")
@CrossOrigin(origins = "*") //this can be acceed by other domain
public class EmployeeController {
	
	
	@GetMapping("/employees/{eid}")
	public EmployeeVO findEmployee(@PathVariable int eid) {
		EmployeeVO employeeVO=new EmployeeVO();
		employeeVO.setName("Mr. Nagendra Kumar");
		employeeVO.setEmail("technohunk100@gmail.com");
		employeeVO.setBalance(122);
		employeeVO.setPhone(1233);
		employeeVO.setEid(eid);
		return employeeVO;
	}
	
	@GetMapping("/employees")
	public List<EmployeeVO> findEmployee() {
		EmployeeVO employeeVO=new EmployeeVO();
		employeeVO.setName("Nagendra Kumar");
		employeeVO.setEmail("technohunk100@gmail.com");
		employeeVO.setBalance(122);
		employeeVO.setPhone(1233);
		
		EmployeeVO temployeeVO=new EmployeeVO();
		temployeeVO.setName("Ashish Kumar");
		temployeeVO.setEmail("amogh13051981@gmail.com");
		temployeeVO.setBalance(35);
		temployeeVO.setPhone(7688);
		
		List<EmployeeVO> employeeVOs=new ArrayList<EmployeeVO>();
		employeeVOs.add(employeeVO);
		employeeVOs.add(temployeeVO);
		
		return employeeVOs;
	}

}
