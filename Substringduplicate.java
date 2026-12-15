import java.util.*;

public class Substringduplicate {

    public static int longestSubstring(String s) {
        int maxLength = 0;
        // Step 1: Generate all substrings
        for(int i=0;i<s.length();i++) {
        	for(int j=i+1;j<=s.length();j++) {
        		String sub=s.substring(i,j);
        		//System.out.println(sub);
        	

        // Step 2: Check for duplicate characters
        boolean duplicate=false;
        for(int k=0;k<sub.length();k++) {
        	for(int l=k+1;l<sub.length();l++) {
        		if(sub.charAt(k) == sub.charAt(l)) {
        			duplicate = true;
        			break;
        		}
        	}
        	if(duplicate) {
        		break;
        	}
        }
        

        // Step 3: Update maxLength
        if(!duplicate && maxLength < sub.length()) {
        	maxLength=Math.max(maxLength, sub.length());
         }
        }
      }
        return maxLength;
      }
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(longestSubstring(s));
        sc.close();
    }
}