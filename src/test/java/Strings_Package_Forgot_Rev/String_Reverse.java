package Strings_Package_Forgot_Rev;

public class String_Reverse {

	public static void main(String[] args) {
		
	String str1 = "bibahk";
	String rev = "";
	
	str1 = str1.toUpperCase();
	
	for(int i=str1.length()-1; i>=0; i--) {
		rev += str1.charAt(i);
		
	}
	System.out.println(rev);
		
	}
}
