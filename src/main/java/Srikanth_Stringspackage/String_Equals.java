package Srikanth_Stringspackage;

public class String_Equals {

	public static void main(String[] args) {

		String str1 = "BEAST";
		String str2 = "BEAST";

		boolean isEqual = true;

		if (str1.length() != str2.length()) {
			isEqual = false;

		} else {
			for (int i = 0; i < str1.length(); i++) {
				if (str1.charAt(i) != str2.charAt(i)) {
					isEqual = false;
				}

			}
		}
		if (isEqual) {
			System.out.println("YES EQUAL");
		}
		else {
			System.out.println("NO NOT EQUAL");
		}

	}

}
