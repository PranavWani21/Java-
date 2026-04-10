package labPractice;

import java.io.BufferedWriter;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TestInheritance {

	public static void main(String[] args) {
		List<Employee> emplst=new ArrayList<Employee>();
		ManagerEmployee m1=new ManagerEmployee(111,"pranav",LocalDate.of(2026, 03, 31),34001,4000);
		ShowTax.showTax(m1);
		
		SalariedEmployee s1=new SalariedEmployee(112,"shubham",LocalDate.of(2024, 07, 14),34765);
		System.out.println(s1);
		System.out.println("tax on gross sal:20% of gross sal:");
		ShowTax.showTax(s1);
		System.out.println("gross salary:"+s1.calGrossSalary());
		
		emplst.add(s1);
		emplst.add(m1);
		
		// Writing into file
		File f = new File("output.txt");
		try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(f,true))){
			for(Employee e: emplst) {
				out.writeObject(e);
			}
			System.out.println("object is stored in file");
		}
		catch(IOException e) {
			System.out.println(e);
		}
		
		// Reading the file
		System.out.println("-----------File read----------------");
		try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(f)) ){
			while(true) {
				try {
					Employee emp =(Employee) in.readObject();
					System.out.println(emp);
				}
				catch(EOFException|ClassNotFoundException eof) {
					break;
				}
			}
		}
		catch(IOException e) {
			System.out.println(e);
		}
		
	}

}
