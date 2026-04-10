package labPractice;

import java.time.LocalDate;

public class ManagerEmployee extends SalariedEmployee implements TaxPayer{
	private double allowance;

	public ManagerEmployee(int empid, String name, LocalDate hiredate, double basic,double allowance) {
		super(empid, name, hiredate, basic);
		this.allowance=allowance;
		
	}

	public double getAllowance() {
		return allowance;
	}

	public void setAllowance(double allowance) {
		this.allowance = allowance;
	}

	@Override
	public String toString() {
		return super.toString()+"ManagerEmployee [allowance=" + allowance + "]";
	}
	
	@Override
	public double calGrossSalary() {
		return super.calGrossSalary()+allowance;
	}
	
	
	// interface method
	@Override
	public double calTax() {
		return calGrossSalary()*0.2;
	}
		
}
