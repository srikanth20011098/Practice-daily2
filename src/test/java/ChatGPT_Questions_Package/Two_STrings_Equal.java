package ChatGPT_Questions_Package;

public class Two_STrings_Equal {

	public static void main(String[] args) {

		String str1 = "BhagavadGeetha";
		String str2 = "BhagavadGeetha";
		boolean isEqual = true;
		
		if(str1.length() != str2.length()) {
			isEqual= false;
			
		}
		else {
			for(int i=0; i<str1.length(); i++) {
				if (str1.charAt(i) != str2.charAt(i)) {
					isEqual = false;
				}
			}
			
		
		}
		if(isEqual) {
			System.out.println("BOTH ARE EQUAL");
		}
		else {
			System.out.println("BOTH ARE NOT EQUAL");
		}
		
		if(str1 == str2) {
			System.out.println(" And Both are Palindrome Too..");
		}
		else {
			System.out.println("BOTH ARE NOT EQUAL STRINGS");
		}
	}

}
