
public class LongestRepeatingSequence {

	public static void main(String[] args) {
		String abc="abcdfffffffhhiiiiiaaff";
		int maxLength = lofindLongestRepeatingSequence(abc);
        System.out.println("Longest repeating character sequence length: " + maxLength);

	}

	private static  int lofindLongestRepeatingSequence(String input) {
		
		if(input==null || input.isEmpty()) {
			return 0;
		}
      int maxCount =1;
      int curretCount =1;
      for(int i =1; i<input.length(); i++) {
    	  if(input.charAt(i) ==input.charAt(i-1)) {
    		  curretCount++;
    		  maxCount =Math.max(maxCount, curretCount);
    	  }else {
    		  curretCount =1;
    	  }
    	  
      }
      return maxCount;
	}
}
