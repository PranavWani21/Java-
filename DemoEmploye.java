package labPractice;

import java.util.Set;

public class DemoEmploye implements Comparable<DemoEmploye> {
	private int empid;
	private String name;
	private Set<String> skills;
	private double balance;
	
	public DemoEmploye(int empid, String name, Set<String> skills, double balance) {
		super();
		this.empid = empid;
		this.name = name;
		this.skills = skills;
		this.balance = balance;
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
	public Set<String> getSkills() {
		return skills;
	}
	public void setSkills(Set<String> skills) {
		this.skills = skills;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	@Override
	public String toString() {
		return "DemoEmploye [empid=" + empid + ", name=" + name + ", skills=" + skills + ", balance=" + balance + "]";
	}
	
	@Override
	public int compareTo(DemoEmploye de) {
		return this.empid - de.getEmpid();
	}
	
}
