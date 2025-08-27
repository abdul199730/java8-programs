
@FunctionalInterface
public interface FunctionInterfaceDemo {
 void singleAbstractMethod();
 //void singleAbstractMethod2();
 
 default void printName() {
	 System.out.println("welcome to Functional interface");
 }
 
 default void printName2() {
	 System.out.println("welcome to Functional interface");
 }
}
