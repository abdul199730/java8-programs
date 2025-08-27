import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicateWithoutInbuilt {

	public static void main(String[] args) {
		List<String> duplicateList = Arrays.asList("Abdul","Majid","Abdul","Shaik");
		//with java 8
		
	
		List<String> uniquList =new ArrayList<String>();
		
		for(int i=0; i<duplicateList.size(); i++) {
			
			boolean isDuplicate = false;
			
			for(int j=0; j<uniquList.size(); j++) {
				if(duplicateList.get(i).equals(uniquList.get(j))) {
					isDuplicate =true; 
					break;
					
				}
			}
			if(!isDuplicate) {
				uniquList.add(duplicateList.get(i));
				
			}
			
		}
		
		System.out.println("found the uniqueList" +uniquList);
		
		
		int number =21;
		if(isPrime(number)) {
			System.out.println(number + " Rrime Number ");
		}else {
			System.out.println(number + " Nor prime number ");
		}
		
		
	}
	
	public static boolean isPrime(int number) {
		if(number<1) {
			return false;
		}
		
		for(int i=2; i<Math.sqrt(number); i++) {
			
			if(number %2 ==0) {
				return false;
			}
		}
		
		return true;
	}
	
}
