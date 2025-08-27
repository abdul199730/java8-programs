import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class MissingNumber {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 4, 5, 6, 9, 11 };

		/*
		 * int number = arr.length + 1; int total = number * (number + 1) / 2; int sum =
		 * 0; for (int nums : arr) { sum += nums; }
		 * 
		 * int missingNumber = total - sum; System.out.println("Missing Number is this"
		 * + missingNumber);
		 */

		/*
		 * Set<Integer> numSet = new HashSet<>(); for (int num : arr) { numSet.add(num);
		 * }
		 * 
		 * int min = arr[0]; int max = arr[arr.length - 1];
		 * 
		 * System.out.println("Missing numbers:");
		 * 
		 * for (int i = min; i <= max; i++) { if (!numSet.contains(i)) {
		 * System.out.print(i + " "); } }
		 */

		int arr1[] = { 1, 2, 4, 5, 6, 7, 8};
		int n = 8;
		int expectedSum = n * (n + 1) / 2;
		int actualSum = Arrays.stream(arr1).sum();
		int missingNumber = expectedSum - actualSum;
		System.out.println(missingNumber);

		System.out.println("checking missing number with another way");
		Set<Integer> numset = new HashSet<Integer>();
//added into set object
		for (int num : arr) {

			numset.add(num);
		}
		
		int min =arr[0];
		int max =arr[arr.length-1];
		
		for(int i=min; i<=max; i++) {
			
			if(!numset.contains(i)) {
				System.out.println(i);
			}
		}
		

	}

}
