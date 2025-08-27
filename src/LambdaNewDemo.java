import java.util.function.BiConsumer;

public class LambdaNewDemo {
	public static void main(String[] args) {
		/*LambdaNewDemo le=new LambdaNewDemo();
		le.add(10, 5);*/
		BiConsumer<Integer, Integer> biconsumer =(a,b)->System.out.println(a+b);
		biconsumer.accept(10, 5);
		BiConsumer<String, Integer> printName = (name, age) -> System.out.print(name + " ");
		BiConsumer<String, Integer> printAge = (name, age) -> System.out.println(age);
		//printAge.accept("Age", 27);
		BiConsumer<String, Integer> combinedConsumer = printName.andThen(printAge);
		combinedConsumer.accept("Alice", 30); 
	}

	/*public void add(int  a,int b) {
		System.out.println(a+b);
	}*/
}
