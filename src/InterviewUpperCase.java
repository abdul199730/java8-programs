import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InterviewUpperCase {
public static void main(String[] args) {
	List<String> list =Arrays.asList("abc",
			"xyz",
			"cde",
			"abcd");
	
	List<String> newList = list.stream().map(String::toUpperCase).collect(Collectors.toList());
	System.out.println(newList);
	List<String> collect = list.stream().map(n-> n+ "").filter(name->name.startsWith("ab")).collect(Collectors.toList());
	System.out.println(collect);
	List<String> collect2 = list.stream().filter(name->name.startsWith("cd")).collect(Collectors.toList());
	System.out.println(collect2);
}
}
