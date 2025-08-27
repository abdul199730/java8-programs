import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class FindNonRepetedChar {

	public static void main(String[] args) {
		String s1 ="swiss";
		
        //System.out.println("First non-repeating character in \"" + s1 + "\": " + findNonreptedUsingJava7(s1)); // Output: w
        
        String s2 ="aabbcc";
        //System.out.println("First non-repeating character in \"" + s2 + "\": " + findNonreptedUsingJava7(s2)); // Output: null
        
        String s3 ="programming";
        System.out.println(findNonreptedUsingJava8(s1));
        //System.out.println("First non-repeating character in \"" + s3 + "\": " + findNonreptedUsingJava7(s3)); // Output: p



		
	}
	
	
	public static Character findNonreptedUsingJava7(String input){

		if(input== null || input.isEmpty()){
            return null; // Or throw an IllegalArgumentException
		}
		Map<Character,Integer> charCount=new LinkedHashMap();

		for(char c:input.toCharArray()){
		//increement the character count
		    charCount.put(c,charCount.getOrDefault(c, 0) + 1);
		}

		for(Map.Entry<Character, Integer> entry: charCount.entrySet()) {
			if(entry.getValue()==1) {
				return entry.getKey();
			}
		}

		return null;
		}

	
	public static Character findNonreptedUsingJava8(String input){

		if(input== null || input.isEmpty()){
            return null; // Or throw an IllegalArgumentException
		}
		//first we will convert input string into IntStram
		Map<Character, Long> collect = input.chars()
				.mapToObj(c ->(char) c)// convert each int to Character
				.collect(Collectors.groupingBy(
						Function.identity(), // group by character itself
						LinkedHashMap::new , // preserve insertion order
						Collectors.counting()));// count how many times each char appears
		
		
		return collect.
				entrySet().stream().
				filter(list ->list.getValue()==1).
				map(Map.Entry::getKey).findFirst().orElse('_');
	}

}
