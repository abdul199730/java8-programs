import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class MergeArrays {
public static void main(String[] args) {
	
	int[] arr1 = {5, 3, 8, 1};
    int[] arr2 = {7, 3, 2, 8, 6};
    
    
    // we need to shot based on the acending order there shoul not be duplicate
    
    Set<Integer> setvalue =new TreeSet();
    
    for(int firsArray:arr1) {
    	setvalue.add(firsArray);
    	
    }
    
    for(int secondArray:arr2) {
    	setvalue.add(secondArray);
    	
    }
   
int[] mergedArray = setvalue.stream().mapToInt(Integer::intValue).toArray();

System.out.println(Arrays.toString(mergedArray));
    
    
    
    
    
    
}
}
