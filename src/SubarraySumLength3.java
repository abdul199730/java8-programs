import java.util.stream.IntStream;

public class SubarraySumLength3 {
	public static void main(String[] args) {
		
		int arr[] ={1,1,1,0,2,5,-2};
		System.out.println("subArray sum length of 3");
		IntStream.range(0, arr.length-2).forEach(i ->{
			
			int sum =arr[i] + arr[i+1] + arr[i+2];
			System.out.println("Subarray: [" + arr[i] + " ," + arr[i+1] + ", " + arr [i+2] + "] -> Sum : " +sum);
		});
	}

}
