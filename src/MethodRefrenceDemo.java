import java.util.HashSet;
import java.util.Set;

public class MethodRefrenceDemo {
 public static void main(String[] args) {
	//find  the missing number in array
	 int arr[] = {1,2,3,4,5,7,9};
	 
		/*
		 * int number =7;//last expected number int expectNumber = number *(number
		 * +1)/2; int ActualSum =Arrays.stream(arr).sum(); int missingNumber
		 * =expectNumber-ActualSum; System.out.println("Missing number: " +
		 * missingNumber);
		 * 
		 */
	 //put all the array element into set for quick lookup
	 Set<Integer> numSet =new HashSet<Integer>();
	 for(int number :arr) {
		 numSet.add(number);
	 }
	 
	 int min =arr[0];
	 int max =arr[arr.length-1];
	 for(int i=min; i<=max; i++ ){
		 if(!numSet.contains(i)) {
             System.out.print(i + " ");
		 }
		 
	 }
	 
}
 
 
}
class Test{
	public static void testImplementation() {
		System.out.println("this is test implementation of your abstract method");
	}
}
