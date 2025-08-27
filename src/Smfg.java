import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;


public class Smfg {
	private String name;
		
	
public Smfg(String name) {
		this.name = name;
	}



@Override
public int hashCode() {
	return 1;
}



@Override
public boolean equals(Object obj) {
	return true;
}



public static void main(String[] args) {
	/*Set s=new HashSet(); 
	
	boolean[] b=new boolean[5];
	b[0] =s.add("a");
	b[1] =s.add(new Integer(42));
	b[2] =s.add("b");
	b[3] =s.add("a");
	b[4] =s.add(new Object());
	for(int i=0; i<b.length; i++) {
		System.out.println(b[i] + " ");
	}
	
	List<String> arrayList=new  ArrayList<String>();
	arrayList.add("a");
	arrayList.add("b");
	
	Iterator<String> iterator = arrayList.iterator();
	while(iterator.hasNext()) {
		System.out.println(iterator.next());
		//arrayList.add("c");

		
	}*/
	
	
	HashMap<Smfg, String> hm =new HashMap<Smfg, String>();
	hm.put(new Smfg("a"), "emp1");
	hm.put(new Smfg("a"), "emp1 ovverried");
	hm.put(new Smfg("b"), "emp2");
	System.out.println(hm.size());
	System.out.println(hm.get(new Smfg("a")));
	//System.out.println(getNumber);
	System.out.println(getNumber());
	
}
public static int getNumber() {
	try {
		return 3;
	}finally {
		return 1;
		
	}
}

}
