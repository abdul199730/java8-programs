import java.util.LinkedHashSet;
import java.util.Set;

public class SynecronMerged {

	public static void main(String[] args) {
		int[] arr1 = {1, 2, 9, 27, 89};
        int[] arr2 = {2, 12, 27, 31, 97};
       //using java 7 i need to merge this
        
        Set<Integer> set =new LinkedHashSet();
        
        for(int first:arr1) {
        	set.add(first);
        }
        for(int second:arr2) {
        	set.add(second);
        }
System.out.println("find the merged array based on acending order" +set);
	}
}
