import java.util.Scanner;

public class ReverseNumber {
public static void main(String[] args) {
	
	int number,rem,reverse=0;
	
	Scanner scanner=new Scanner(System.in);
	System.out.println("Enter any number");
	number =scanner.nextInt();
	
	while (number>0) {
		rem = number%10;
		reverse =reverse*10+rem;
		number =number/10;
	}
	System.out.println("Reverse :"+reverse);
}
}
