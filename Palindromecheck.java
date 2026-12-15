import java.util.*;
public class Palindromecheck{
	public boolean isPalindrome(String s) {
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev=rev+ s.charAt(i);
		}
		if(s.equals(rev)) {
			return true;
		}
		return false;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		Palindromecheck obj = new Palindromecheck();
	    System.out.println(obj.isPalindrome(s));
	    
	    sc.close();
	}
}