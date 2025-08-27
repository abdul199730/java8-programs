import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class CapgemeniInterview {
	public static void main(String[] args) {
		Map<Emp, Integer> aMap = new HashMap<>();
		/*
		 * aMap.put((new Emp(1, "ram", 200)); aMap.put(new Emp(1, "ram", 200));
		 */
		/*aMap.put(new Emp(1, "ram",200),100);
		aMap.put(new Emp(1, "ram",200),200);
		 
		System.out.println(aMap.get(new Emp(1, "ram", 0)));*/
		
		List<Integer> listof=Arrays.asList(1,2,4,6);
		int sumOfevne=listof.stream().filter(number ->number %2 ==0).reduce(0, Integer::sum);
		System.out.println(sumOfevne);
		
		int sumOfodd=listof.stream().filter(number ->number %2 !=0).reduce(0, Integer::sum);
		
		//Write a program to find second duplicate number from the given list.
        List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 5, 3, 6, 2);
         Set<Integer> seen=new HashSet();
        List<Integer> duplicate = numbers.stream().
        filter(number -> !seen.add(number))//alredy seen duplicate
        .collect(Collectors.toList());
        if(duplicate.size() >=2) {
        	System.out.println("second duplicate" +duplicate.get(2));
        }else {
        	System.out.println("les than two duplicat found");
        }
        
        
        String str ="Java is a Good Programming Language";
        
String reversString = Arrays.stream(str.split(" "))
.map(word ->new StringBuilder(word).reverse().toString()).collect(Collectors.joining(" "));       
        
    
System.out.println(reversString);


	}

}
