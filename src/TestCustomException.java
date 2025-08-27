
public class TestCustomException {
	public static void checkAge(int age) throws InvalidAgeException {
		if(age<18) {
			throw new InvalidAgeException("Age must be at least 18.");
		}else {
            System.out.println("Valid age.");

		}
		
	}
public static void main(String[] args) {
	/*try {
		checkAge(19);
	} catch (InvalidAgeException e) {
        System.out.println("Caught: " + e.getMessage());
	}*/
	
	//print the pyarmid
	int number =5;
	
	for(int i=1; i<=number; i++) {
		//inner loop for printing space
		for(int j =1; j > 0; j--) {
			System.out.print(" ");
		}
		
		//for printing the start pattern
		for(int k=1; i< 2 *i-1; k++) {
			System.out.print("*");
		}
        // Move to the next line after completing each row

		System.out.println(" ");
	}
}
}
