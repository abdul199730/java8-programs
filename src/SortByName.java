import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortByName {

	public static void main(String[] args) {
//this is asked in synechron for second interview
		 List<Employee> list = new ArrayList<>();
	        list.add(new Employee("Zaid", 109));
	        list.add(new Employee("Abdul", 99));
	        list.add(new Employee("John", 118));
	        
	        //list.sort((e1,e2) ->e1.getName().compareTo(e2.getName()));
	        List<Employee> collect = list.stream()
	                   .sorted(Comparator.comparing(Employee::getAge)
	                                     .thenComparing(Employee::getName))
	                   .collect(Collectors.toList());	
	        System.out.println(collect);
	        for(Employee employee:list) {
	        	System.out.println(employee);
	        }

	}

}
