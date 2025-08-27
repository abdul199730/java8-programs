import java.io.FileNotFoundException;
import java.io.IOException;

public class TechMahindra 
{
  public TechMahindra returnData() throws NullPointerException    
{   
System.out.println("TechMahindra method");
 return null; 
}

 
 } 
class Child extends TechMahindra { 
	
	public  Child returnData() throws  NullPointerException   {   
	 System.out.println("Child method");

 return null;
 }
 public static void main(String[] args) {
	 TechMahindra c1=new Child();
	 c1.returnData();
	
}
 }