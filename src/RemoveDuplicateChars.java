import java.util.LinkedHashSet;

public class RemoveDuplicateChars {

	
	public static void main(String[] args) {
        String input = "programming";
        //LinkedHashSet maintains insertion order while removing duplicates.

        LinkedHashSet<Character> set =new LinkedHashSet<Character>();

for(char c:input.toCharArray()) {
	
	set.add(c);
}
 
StringBuilder sb = new StringBuilder();

for(char c:set) {
	sb.append(c);
	
}
System.out.println(sb.toString());



        
	}
}
