import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MegeTwoEmployeeList {
	
public static void main(String[] args) {
	List<Employee> list1=new ArrayList<Employee>();
	list1.add(new Employee("alice",30));
	list1.add(new Employee("Bob",25));
	
	List<Employee> list2=new ArrayList<Employee>();
	
	list2.add(new Employee("Charlie", 35));
	list2.add(new Employee("Diana", 28));
	
	List<Employee> mergedList =new ArrayList<Employee>(list1);
	
	mergedList.addAll(list2);
	System.out.println(mergedList);
	
	//sort by age
	
	/*
	 * Collections.sort(mergedList, Comparator.comparingInt((Employee
	 * e)->e.age).reversed());
	 * 
	 * for(Employee e:mergedList) { System.out.println(e); }
	 */
}
}
