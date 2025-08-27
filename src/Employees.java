import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


public class Employees {

	private String name;
	private String location;
	private double slary;
	
	
	
	public Employees() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public Employees(String name, String location, double slary) {
		super();
		this.name = name;
		this.location = location;
		this.slary = slary;
	}


	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Double getSlary() {
		return slary;
	}
	public void setSlary(double slary) {
		this.slary = slary;
	}
	@Override
	public String toString() {
		return "Employees [name=" + name + ", location=" + location + ", slary=" + slary + "]";
	}
	
	public static void main(String[] args) {
		List<Employees> employeeList = Arrays.asList(new Employees("majid", "kulra", 20000.d)
				      ,new Employees("xyxz", "test", 40000.d),
				      new Employees("Test", "ves", 50000.d),
				      new Employees("Test", "ves", 30000.d));
		//OptionalDouble max = employeeList.stream().mapToDouble(Employees::getSlary).min();
		
		//max.ifPresent(salary ->System.out.println("Salary:: " +salary));
		
		//employeeList.stream().map(Employees::getSlary).distinct()
		//.sorted(Comparator.reverseOrder()).skip(2).findFirst().ifPresent(System.out::println);
	        //find the third higest salary employee
		//employeeList.stream().map(Employees::getSlary)
		//.distinct().sorted(Comparator.reverseOrder())
		//.skip(3).findFirst().ifPresent(System.out::println);
		
		//find the top 3 higest salar from
		
		employeeList.stream().
		sorted(Comparator.comparing
				(Employees::getSlary).
				reversed()).limit(3).collect(Collectors.toList()).forEach(System.out::println);
		
		//System.out.println("third higest salary::" +findThirdSalary);
		/*
		 * Optional<Double> SecondHigestSalary =
		 * employeeList.stream().map(Employees::getSlary).
		 * sorted(Comparator.reverseOrder()).skip(2).findFirst();
		 * 
		 * SecondHigestSalary. ifPresent(salary -> System.out.println("Second higest" +
		 * SecondHigestSalary));
		 */
		
		
	
	}
	
	
	
}
