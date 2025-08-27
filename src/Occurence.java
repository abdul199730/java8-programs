import java.util.HashMap;
import java.util.Map;

public class Occurence {

	public static void main(String[] args) {
		String str ="Madam";
		char[] charArray = str.toCharArray();
		//take hasmap for key and values pairs Character as key and Integer as values

		Map<Character,Integer> charactercoutnmap=new HashMap();
		
		for(char ch:charArray) {
			if(charactercoutnmap.containsKey(ch)) {
				//if character is present in charactercoutnmap map then increement this
				charactercoutnmap.put(ch, charactercoutnmap.get(ch) +1);
			}else {
				//if charater is not present then charactercoutnmap with 1 and its value
				charactercoutnmap.put(ch, 1);

			}
			
		}
		//the  we need to iterate charactercoutnmap in foreach loop
	for(Map.Entry entry:charactercoutnmap.entrySet()) {
		System.out.println(entry.getKey()+ " " +entry.getValue());
		
		
	}
		
	}
}
