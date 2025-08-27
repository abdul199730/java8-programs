import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MoveZerosInPlace {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>(Arrays.asList(0,1,3,0,2,8,90,0,5));
		int insertPos =0;
		//move all non zero to the front
		for(int i =0; i< list.size(); i++) {
			if(list.get(i) !=0) {
				list.set(insertPos, list.get(i));
				insertPos++;
			}
		}
		//fill the remaining position with zeros
		
		for(int i=insertPos; i<list.size(); i++) {
			list.set(i, 0);
			
		}
		System.out.println(list);

	}
}
