import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FlatMap {
public static void main(String[] args) {
	List<String> asList = Arrays.asList("Abdul","shaikh");
	
	List<Integer> collect = asList.stream().map(String::length).collect(Collectors.toList());//transform each string into their length
	
	System.out.println(collect);
	
	Stream.of("a","b","c","d").map(String::toUpperCase).forEach(System.out::println);//Transform each element to uppercase
	//flat example
	List<String> lines = Arrays.asList("Java is fun", "Streams are powerful");
	List<String> words = lines.stream()
	    .flatMap(line -> Arrays.stream(line.split(" ")))  // splits and flattens
	    .collect(Collectors.toList());

	System.out.println(words);

}
}
