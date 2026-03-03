package com.codemyth.model;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Employee")
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long empid;

	
	@NotEmpty(message = "Name can not be empty")
	@Size(min = 5, max = 20, message = "Name length should be between 5 and 20") 
	@Column(name = "emp_name")
	private String empname;
	
	
	@Email(message="email is not valid")
    @Column(name = "emp_email")
	private String empemail;

	@Column(name = "emp_salary")
	private Float empsalary;

	
    @Min(value = 18, message = "Age must be between 18 and 30")
    @Max(value = 30, message = "Age must be between 18 and 30")
	@Column(name = "emp_age")
	private Integer empage;

	@Column(name = "emp_city")
	private String empcity;


}
