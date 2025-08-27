import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


public class Pelendrom {
public static void main(String[] args) {
	String str="Majid";
	
	
//using java 8
	//We use reduce() to prepend each character (ch + rev), which naturally reverses the order.
	String reduce = str.chars().mapToObj(c ->String.valueOf((char)c)).reduce("", (rev,ch) ->ch +rev);
	System.out.println("using java 8");
	System.out.println(reduce);
	
	System.out.println(reversString(str));
	
	List<String> listObj 
	= Arrays.asList("Rohit","kohli","Dhoni");
	String filter = listObj.stream().filter(name ->"kohli".equals(name)).findFirst().get();
	
	System.out.println(filter);
	
	String str2 ="javatpoint";
	
	int number =122;
	if(isPelendromNumb(number)) {
		System.out.println(number+ "is a pelendrom");
	}else {
		System.out.println(number + "not a pelendroom");
	}
	
	//Map<Character,Long> frequecny =str2.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors
		//	.counting()));
	System.out.println(nonRepeatedChar(str2));
	
}

public static char nonRepeatedChar(String input) {
	//input.chars()
	//Converts the string into an IntStream of Unicode code points for each character.
	//Example: "abc" → Stream of [97, 98, 99]
	
	Map<Character,Long> frequecny =input.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors
			.counting()));
	
	System.out.println(frequecny);
	return frequecny.entrySet().stream().filter(e ->e.getValue() ==1).map(Map.Entry::getKey).findFirst().orElse('_');
	
	
}

public static String reversString(String input) {
	return new StringBuilder(input).reverse().toString();
}

public static boolean isPelendromNumb(int num) {
	
	int originalNumber = num;
	int reverseNumber =0;
	
	while(num != 0) {
		int reminder =num %10;
		reverseNumber =reverseNumber *10 +reminder;
		num = num /10;
	}
	return originalNumber==reverseNumber;
	
}

}
