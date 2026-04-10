package labPractice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DemoEmployeStream {
	public static List<DemoEmploye> data(){
		List<DemoEmploye> emp = new ArrayList<DemoEmploye>();
		emp.add(new DemoEmploye(103,"tejas",Set.of("tally","excel","power bi"),6532));
		emp.add(new DemoEmploye(101,"pranav",Set.of("python","java","dbms"),4532));
		emp.add(new DemoEmploye(104,"mayur",Set.of("spring",".net","angular"),6532));
		emp.add(new DemoEmploye(102,"lokesh",Set.of("r","c++","c"),3432));
		emp.add(new DemoEmploye(106,"lokesh",Set.of("r2","c++2","c2"),34322));
		return emp;
	}
	
	public static void main(String[] args) {
		List<DemoEmploye> emp = data();
		Stream<DemoEmploye> stream = emp.stream();
		emp.forEach(System.out::println);
		System.out.println("----------remove emp-------------");
		emp.removeIf((e)->e.getEmpid()==103);
		emp.forEach(System.out::println);
		
		emp.add(new DemoEmploye(103,"tejas",Set.of("tally","excel","power bi"),6532));
		
		System.out.println("--------------update emp-------------------");
		stream.filter((e)->e.getEmpid()==103).findFirst().ifPresent((e)->e.setName("Tejas"));
		emp.forEach(System.out::println);
		
		System.out.println("--------------filter by skill c++-------------------");
		stream = emp.stream();
		Predicate<DemoEmploye> byskill= (e)->e.getSkills().contains("c++");
		stream.filter(byskill).forEach(System.out::println);
		
		System.out.println("--------------filter by skill tally-------------------");
		stream = emp.stream();
		Stream<DemoEmploye> stream1=stream.filter((e)->e.getSkills().contains("tally"));
		stream1.forEach(System.out::println);
		
		System.out.println("--------------filter by salary-------------------");
		Stream<DemoEmploye> stream11 = emp.stream();
		Stream<DemoEmploye> stream12=stream11.filter((e)->e.getBalance() > 3000 && e.getBalance() <4600);
		stream12.forEach(System.out::println);
		
		System.out.println("--------------Grouping by dept-------------------");
		stream = emp.stream();
		Map<String, List<DemoEmploye>> bydept= stream.collect(Collectors.groupingBy(DemoEmploye::getName));
		bydept.forEach((k,v)->System.out.println(k+":"+v));
		
		System.out.println("--------------Grouping by name:salary-------------------");
		stream=emp.stream();
		Map<String,Double> bynamesal= stream.collect(Collectors.groupingBy(DemoEmploye::getName, Collectors.summingDouble(DemoEmploye::getBalance)));
		bynamesal.forEach((k,v)->System.out.println(k+":"+v));
		
		System.out.println("--------------sort by empid-------------------");
		stream=emp.stream();
		stream.sorted().forEach(System.out::println);
		
		System.out.println("--------------Sort by emp name capital letter will come first-------------------");
		stream= emp.stream();
		Comparator<DemoEmploye> byname=Comparator.comparing(DemoEmploye::getName);
		stream.sorted(byname).forEach(System.out::println);
		
		
		System.out.println("--------------Min/Max/Avg-------------------");
		stream = emp.stream();
		Optional<DemoEmploye> min= stream.min(Comparator.comparing(DemoEmploye::getBalance));
		min.ifPresent(System.out::println);
		
		stream=emp.stream();
		Optional<DemoEmploye>max=stream.max(Comparator.comparing(DemoEmploye::getBalance));
		max.ifPresent(System.out::println);
		
		stream=emp.stream();
		OptionalDouble avg=stream.mapToDouble(DemoEmploye::getBalance).average();
		System.out.println(avg);
		
		
	}
}
