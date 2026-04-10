package labPractice;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Employee implements Serializable{
	protected int empid;
	protected String name;
	protected LocalDate hiredate;
	
	
	public Employee(int empid, String name, LocalDate hiredate) {
		super();
		this.empid = empid;
		this.name = name;
		this.hiredate = hiredate;
	}
	
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public LocalDate getHiredate() {
		return hiredate;
	}
	public void setHiredate(LocalDate hiredate) {
		this.hiredate = hiredate;
	}
	@Override
	public String toString() {
		return "Employee [regno=" + empid + ", name=" + name + ", hiredate=" + hiredate + "]";
	}
	
	public abstract double calGrossSalary();
}
