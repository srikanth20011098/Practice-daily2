package Srikanth_Stringspackage;

public class String_Vowels {
	public static void main(String[] args) {

		String str = "Khabib_Nurmagomedov";

		str = str.toUpperCase();
		int vowels = 0, conso = 0, digits = 0, spaces = 0, underscore = 0;

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch >= 'A' && ch <= 'Z') {
				if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
					
					System.out.println(ch + " :- vowel"
							+ ""); vowels++;
				} else {
					conso++;
				}
			}
			if (ch >= 0 && ch <= 9) {
				digits++;
			} else if (ch == '_') {
				underscore++;
			} else if (ch == ' ') {
				spaces++;
			}
		}

		System.out.println("Vowels are : " + vowels);
		System.out.println("conso are : " + conso);
		System.out.println("digits are : " + digits);
		System.out.println("spaces are : " + spaces);
		System.out.println("underscore are : " + underscore);
	}

}
