import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FullName {

	public static void main(String[] args) {
		List<String[]> names = Arrays.asList(new String[] {"Abdul", "Majid"},
		new String[] {"Majid","Shaikh"});
		
	  List<String> fullName=names.stream().map(name ->name[0] + " " + name[1]).collect(Collectors.toList());
	
	  fullName.forEach(System.out::println);
	
	List<String> asList = Arrays.asList("Java is fune","power of ai");
	List<String> word = asList.stream().flatMap(name ->Arrays.stream(name.split(" "))).collect(Collectors.toList()); //split and flatten
	System.out.println(word);
	
	List<String> fullnameFetch = Arrays.asList("Abdul", "Majid");
	
	String fullNames = fullnameFetch.stream().collect(Collectors.joining(" "));
	System.out.println(fullNames);
	
	
	}
	
}
