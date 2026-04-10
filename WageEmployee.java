package labPractice;

import java.time.LocalDate;

public class WageEmployee extends Employee{
	private double wage;
	private int hrs;
	public WageEmployee(int empid, String name, LocalDate hiredate,double wage,int hrs) {
		super(empid, name, hiredate);
		this.wage=wage;
		this.hrs=hrs;
	}
	
	@Override
	public double calGrossSalary() {
		return wage*hrs;
	}
}
