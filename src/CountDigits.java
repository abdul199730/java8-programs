
public class CountDigits {
public static void main(String[] args) {
	
	int number =35756;
	
	long count = String.valueOf(number)//convert the integer into the string
	.chars() // Create IntStream of characters
	.filter(Character::isDigit).count();//count all digit character
	
   // System.out.println("Total digits in " + number + " = " + count);
    System.out.println(count);

    
    
   

}
}
