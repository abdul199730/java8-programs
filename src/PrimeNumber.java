import java.util.Scanner;

public class PrimeNumber {
	public static void main(String[] args) {
		
		Scanner scanner =new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number = scanner.nextInt();
		if(isPrimer(number)) {
			System.out.println(number + "prime number. ");	
		}else {
			System.out.println(number + "not a prime number. ");	

		}
		
	}

	private static boolean isPrimer(int number) {
     for(int i =2; i<=number / 2; i++) {
    	 if(number % i == 0) {
    		 return false;
    		 
    	 }
     }
		
		return true;
	}

}
