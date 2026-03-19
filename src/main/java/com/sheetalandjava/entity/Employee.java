package com.sheetalandjava.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity(name= "employees")
public class Employee {
	
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Integer id;
	
	@NotBlank(message = "Name can not be empty")
	@Size(min= 5, max= 10, message="Name should be min 5 and max 10 char")
	private String name;
	
	@NotBlank(message = "Email can not be empty")
	@Email(message="Email Not Valid")
	private String email;
	
	@NotBlank(message = "Password can not be empty")
	@Pattern(regexp="^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$", message="Password must be atleast 8 char long, contains 1 special char, 1 uppercase letter")
	private String password;
	
	@NotBlank(message = "Address can not be empty")
	private String address;
	
	@NotNull(message = "Salary can not be null")
	@Positive(message="Salary should be positive")
	private Double salary;
	
	@NotBlank(message = "Dep can not be empty")
	private String dep;
	
	@NotBlank(message = "Gender can not be empty")
	private String gender;

}
