import java.util.Arrays;

public class Angram {
	public static void main(String[] args) {
		String s1="majid";
		String s2="dijam";
		//System.out.println(anagramString(s1,s2));
		
		System.out.println(isAngram(s1, s2));
				
	}
	public static boolean anagramString(String s,String t) {
		
		if(s.length() !=t.length()) {
			return false;
		}else {
			char[] first = s.toCharArray();
			char[] second = t.toCharArray();
			Arrays.sort(first);
			Arrays.sort(second);
			return Arrays.equals(first, second);
		}
		
		
		
		
		
		
		
	}
	
	public static boolean isAngram(String str1,String str2) {
		if(str1.length() != str2.length()) {
			return false;
		}else {
			char[] ch1=str1.toCharArray();
			char [] ch2=str2.toCharArray();
			
			Arrays.sort(ch1);
			Arrays.sort(ch2);
			return Arrays.equals(ch1, ch2);
			
		}
		
	}
	
	

}
