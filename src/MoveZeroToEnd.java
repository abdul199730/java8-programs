import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class MoveZeroToEnd {

	public static void main(String[] args) {
		List<Integer> input = Arrays.asList(0,1,3,0,2,8,90,0,5);
		//count the number of zero
		long zerocount = input.stream().filter(i-> i==0).count();
		List<Integer> result = input.stream().filter(i-> i !=0).collect(Collectors.toList());
		//ad zero at the end
		result.addAll(Collections.nCopies((int)zerocount, 0));
		System.out.println(result);
	}
}
