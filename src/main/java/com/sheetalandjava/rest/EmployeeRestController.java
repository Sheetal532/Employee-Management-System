package com.sheetalandjava.rest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sheetalandjava.entity.Employee;
import com.sheetalandjava.repo.EmployeeRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/emp")
@CrossOrigin(origins= "http://localhost:4200")
public class EmployeeRestController {

    private final BCryptPasswordEncoder encoder;
	
	@Autowired
	AuthenticationManager authenticationManager;                                                                                                                                                                                                                                                 
	
	@Autowired
	EmployeeRepository employeeRepository;

    EmployeeRestController(BCryptPasswordEncoder encoder) {                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             
        this.encoder = encoder;
    }
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        employeeRepository.deleteById(id);
        return ResponseEntity.ok("Employee deleted successfully");
    }


    
    @PutMapping("/update")
    public Employee update(@RequestBody Employee employee)
    {
    	Employee save=employeeRepository.save(employee);
    	
    	return save;
    }
    
	@GetMapping("/byid/{id}")
	public ResponseEntity<Employee> getById(@PathVariable Integer id)
	{
		Optional<Employee> byId= employeeRepository.findById(id);
		if(byId.isPresent())
		{
			Employee employee= byId.get();
			System.out.println(employee);
			
//			Map<String , Employee> map= new HashMap<String, Employee>();
//			map.put("Employee", employee);
			
			return new ResponseEntity<Employee>(employee, HttpStatus.OK);
		}
		
		//res.Employee.name
		else {
		
		     throw new RuntimeException("Employee Not Found");
		}
		
	}
	
	@PostMapping("/login")
	public ResponseEntity<Map<String, String>> login(@RequestParam String username, @RequestParam String password)
	{
		try {
		Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken
				(username, password));
		
		SecurityContextHolder
		.getContext().setAuthentication(authentication);
		Map<String, String> map= new HashMap<String, String>();
		map.put("Message", "LOGIN SUCCESS");
		
		return ResponseEntity.ok(map);
		}
		catch(Exception e)
		{
			
		    Map<String, String> map= new HashMap<String, String>();
			map.put("Message", "INVALID CREDENTIALS");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
			.body(map);
		}
		
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Employee>> getAllEmployees()
	{
		List<Employee> employees = employeeRepository.findAll();
		return new ResponseEntity<List<Employee>>(employees, HttpStatus.OK);
	}
	

	
	@PostMapping("/save")
	public ResponseEntity<?> saveEmployee(@Valid @RequestBody Employee employee, BindingResult result)
	{
		if(result.hasErrors())
		{
			Map<String, String> response=new HashMap<String, String>();
			
			result.getFieldErrors().forEach(error ->
			response.put(error.getField(), error.getDefaultMessage()));
			
			return ResponseEntity.badRequest().body(response);
		}
		
		
		System.err.println(employee);
		employeeRepository.save(employee);
		Map<String, String> response= new HashMap<>();
		response.put("message", "Employee Registered Successfully");
		
		return ResponseEntity.ok(response);
		
	}

}
