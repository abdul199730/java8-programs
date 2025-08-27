package javaSeprateInterview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StringBased {
public static void main(String[] args) {
	
	
	List<String> strs=Arrays.asList("Subham","Rakes","cHATBOT","sRS","Social Regitry","sRS");
	strs.stream().forEach(System.out::println);
	//converting into lowercase all word
	 List<String> result = strs.stream().map(value ->value.toLowerCase()).collect(Collectors.toList());
	 System.out.println("Result"+result);
	 //count number of element
	 long count = strs.stream().count();
	 System.out.println(count);
	 
	 //remove duplicate
	 
	 List<String> removeDuplicate = strs.stream().distinct().collect(Collectors.toList());
	 System.out.println(removeDuplicate);
	 
	 //filter String starting with A
	 List<String> filterWithA = strs.stream().filter(name -> name.startsWith("S")).collect(Collectors.toList());
	 System.out.println(filterWithA);
	 
	 //count duplicate
	 Map<String, Long> totalDuplicateCount = strs.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	 
	 System.out.println(totalDuplicateCount);
	 
	 //Sort Alfabetically
	 strs.stream().sorted(String.CASE_INSENSITIVE_ORDER).collect(Collectors.toList()).forEach(System.out::println);
	 
	 //find the longest String
	 Optional<String> max = strs.stream().max(Comparator.comparingInt(x -> x.length()));
	 System.out.println("find the max" +max);
	 
	 //join string
	 String results = strs.stream().collect(Collectors.joining(","));
	 System.out.println(results);
	 
}
}
