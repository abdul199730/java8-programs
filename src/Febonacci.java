import java.util.Scanner;

public class Febonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number");
		int number = 6;
		int first = 0;
		int second = 1;
		int next;
		System.out.println("Fibonecci series");
		for (int i = 0; i <= number; i++) {
			System.out.println(first+ " ");
			next =second+first;//1+0
			first =second;//1
			second =next;

		}
	}

}
