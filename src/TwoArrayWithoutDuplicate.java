import java.util.Arrays;
import java.util.stream.IntStream;

public class TwoArrayWithoutDuplicate {

	public static void main(String[] args) {
		
		int [] a= {1,2,4};
		int [] b= {1,2,4};
		
		int[] mergedtwo =IntStream.concat(Arrays.stream(a), Arrays.stream(b).distinct().sorted()).toArray();
		System.out.println(Arrays.toString(mergedtwo));
		
		
	}
	
}
