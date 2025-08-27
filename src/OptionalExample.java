import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class OptionalExample {
public static void main(String[] args) {
	Optional<String> name = Optional.of("Majid");
	name.ifPresent(System.out::println);
	//sort the number by acending order
//List<Integer> number = Arrays.asList(1,3,5,7,8,9);
//number.stream().sorted(Collections.reverseOrder()).collect(Collectors.toList());
//Collections.sort(number,Collections.reverseOrder());
//System.out.println(number);

/*Integer number[] = {1,3,5,7,8,9};

Arrays.sort(number,Collections.reverseOrder());

System.out.println("Sorted array:");
for(int num:number) {
	System.out.println(num);
	*/
	//sortinh the name in ascending order
	List<Employee> employees = Arrays.asList(
            new Employee("Alice", 30),
            new Employee("Bob", 25),
            new Employee("Charlie", 28)
        );
	//employees.sort(Comparator.comparing(Employee::getName).reversed());
	//employees.forEach(System.out::println);
	 List<Employee> sortedByNameAndAge = employees.stream()
    .sorted(Comparator.comparing(Employee::getAge).thenComparing(Employee::getName))
    .collect(Collectors.toList());
	
	System.out.println("-----------");
	System.out.println(sortedByNameAndAge);
}


}

