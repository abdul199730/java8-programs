//create final class so to prevent subclassing
public final class Dexian {

//second i will make the field private final so their is no direct access and can't be changes
	private final String name;
	private final double salary;
	private final String department;
	//constructor initilize all fiels once
	private Dexian(String name, double salary, String department) {
		this.name = name;
		this.salary = salary;
		this.department = department;
	}
	
	//fourth we need to provide only getter method if no setter method provide so filled cant be modified
	
	public String getName() {
		return name;
	}
	
	public double getSalary() {
		return salary;
	}
	
	public String getDepartment() {
		return department;
	}
	
	
	
	
	@Override
	public String toString() {
		return "Dexian [name=" + name + ", salary=" + salary + ", department=" + department + "]";
	}

	public static void main(String[] args) {
		
		
		
	}
	
	
	
}

