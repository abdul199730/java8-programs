import java.util.Arrays;
import java.util.Collections;

public class Synecron {
public static void main(String[] args) {
	//we need to revers string
	String input="welcome to synecron";
	
	//using java 7
	/*String word[] =input.split(" ");
	StringBuilder reverseString=new StringBuilder();
	for(int i=word.length-1; i>=0; i--) {
		reverseString.append(word[i]);
		if(i !=0) {
			reverseString.append(" ");
		}
	}
	System.out.println(reverseString.toString());*/
	String output = String.join(" ", Arrays.asList(input.split(" "))
			.stream().collect(java.util.stream.Collectors.collectingAndThen(java.util.stream.Collectors.toList(), list ->{
				Collections.reverse(list);
				return list;
			})));
	
	System.out.println(output);
	
	
	
	
	
}
}
