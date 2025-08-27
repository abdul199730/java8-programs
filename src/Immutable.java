import java.util.ArrayList;
import java.util.List;
//first we need to make class as final so subclass can not exted
public final class Immutable {
 //second we need to make every field as private final so it cant be changes 
	private final int id;
	private final String name;
	private final List<String> phoneNumber;
	//third we intilize constructor once
	public Immutable(int id, String name, List<String> phoneNumber) {
		super();
		this.id = id;
		this.name = name;
		this.phoneNumber = new ArrayList<String>(phoneNumber);
	}
	//forth we provide only getter so no modifcation will be there
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public List<String> getPhoneNumber() {
		return new ArrayList<String>();
	}
	@Override
	public String toString() {
		return "Immutable [id=" + id + ", name=" + name + ", phoneNumber=" + phoneNumber + "]";
	}
	
	
	public static void main(String[] args) {
		List<String> obj=new ArrayList<String>();
		obj.add("9324349202");
		
		Immutable object=new Immutable(2,"Abdul",obj);
		System.out.println(object);
		obj.add("9022499040");
		
		obj.add("9022499012");
		obj.add("9022499013");
		System.out.println(object);

		
	}
	
}
