import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Employee {

	private String name;
	private int age;

	public Employee(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", age=" + age + "]";
	}

	public static void main(String[] args) {

		List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
		List<Integer> list2 = Arrays.asList(3, 4);
		List<Integer> lis3 = Arrays.asList(3,4,5, 6, 7);

		List<Integer> findCommonElement = list1.stream().filter(list2::contains).filter(lis3::contains)
				.collect(Collectors.toList());
		System.out.println("Common element here::" + findCommonElement);
		
		//using java 7
		
		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(13);
		list.add(12);
		list.add(11);
		
		List<Integer> list3 = new ArrayList<>();
		list3.add(10);
		list3.add(13);
		list3.add(113);
		list3.add(112);
		list3.add(111);
		//before retainAll
		System.out.println(list);
		System.out.println(list3);
		list.retainAll(list3);
		System.out.println("After retain all");
		//after retainAll
		System.out.println(list);
		//System.out.println(list3);
		/*
		 * String name ="Majidd"; //write a program to get frequency of each character
		 * in decending order Map<Character,Integer> countOfFrequenct=new HashMap< >();
		 * for(char ch:name.toCharArray()) { countOfFrequenct.put(ch,
		 * countOfFrequenct.getOrDefault(ch, 0)+1); }
		 * 
		 * List<Map.Entry<Character,Integer>> sortedList = new
		 * ArrayList<>(countOfFrequenct.entrySet()); sortedList.sort((e1,e2)
		 * ->e2.getValue().compareTo(e1.getValue()));
		 * 
		 * System.out.println("Frequency dececnding order");
		 * 
		 * for(Map.Entry<Character, Integer> entry:sortedList) {
		 * System.out.println(entry.getKey() + " = " +entry.getValue());
		 * 
		 * }
		 */

	}
}
