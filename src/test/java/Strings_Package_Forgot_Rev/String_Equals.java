package Strings_Package_Forgot_Rev;

public class String_Equals {
	public static void main(String[] args) {
		
		String str1 = "Khamzat Chimaev";
		String str2 = "Khamzat Chimaev";
		
		boolean isEqual = true;
		
		if(str1.length() != str2.length()) {
			isEqual =false;
			
		}
		else {
			
			for(int i =0; i<str1.length(); i++) {
				
				if(str1.charAt(i) != str2.charAt(i)) {
					isEqual = false;
				}
			}
			
			if(isEqual) {
				System.out.println("BOTH ARE EQUAL");
			}
			else {
				System.out.println("BOTH ARE NOT EQUAL");
			}
		}
	}

}
