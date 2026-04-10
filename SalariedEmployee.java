package labPractice;

import java.time.LocalDate;

public class SalariedEmployee extends Employee implements TaxPayer{
	private double basic;

	public SalariedEmployee(int empid,String name,LocalDate hiredate,double basic) {
		super(empid,name,hiredate);
		this.basic=basic;
	}

	public double getBasic() {
		return basic;
	}

	public void setBasic(double basic) {
		this.basic = basic;
	}

	@Override
	public String toString() {
		return super.toString()+"SalariedEmployee [basic=" + basic + "]";
	}
	
	@Override
	public double calGrossSalary() {
		return basic+basic*0.4+basic*0.12;
	}
	
	public double calNetSalary() {
		return calGrossSalary() - calTax();
	}
	
	//calculate tax interface method
	@Override
	public double calTax() {
		return calGrossSalary()*0.2;
	}
	
}
