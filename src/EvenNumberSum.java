import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EvenNumberSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numbers = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

		int sum = Arrays.stream(numbers).filter(num -> num % 2 == 0).sum();

		System.out.println("Sum of even numbers: " + sum);
		
		System.out.println("using list Intger----------");
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		//int sum2 = list.stream().filter(num ->num %2 !=0).mapToInt(Integer::intValue).sum();
		//System.out.println("sum2 +"+sum2);
		
		int even = list.stream().filter(num -> num %2 ==0).mapToInt(Integer::intValue).sum();
		System.out.println("Even Number" +even);
		int odd = list.stream().filter(num -> num %2 !=0).mapToInt(Integer::intValue).sum();
		System.out.println("Odd Number" +odd);
		
		//we want to print both on one place
		Map<Boolean, Integer> sumMap  = list.stream().
		collect(Collectors.partitioningBy
				(number -> number %2==0,Collectors.summingInt(Integer::intValue)));
		
		System.out.println("Sum of Even Numbers: " + sumMap.get(true));
        System.out.println("Sum of Odd Numbers: " + sumMap.get(false));



	}

}
