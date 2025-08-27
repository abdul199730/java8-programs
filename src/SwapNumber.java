import java.util.Scanner;

public class SwapNumber {
	
public static void main(String[] args) {
	Scanner scanner=new Scanner(System.in);
	
	System.out.println("Enter the first number");
	int a =5;
	System.out.println("Enter the second number");
	int b=10;
	System.out.println("Before swaping: a =" + a + ", b = " +b);
	a =a+b;//15
	b=a-b;//5
	a=a-b;//15-5=10
	System.out.println("after swaping: a =" + a + ", b = " +b);

}
}
