package Strings_Package_Forgot_Rev;

public class String_Vowels {

	public static void main(String[] args) {

		String str1 = "Kondalu Kunalu Addamai Thagilina... Bandaraathi Loyale NiLuvuna Cheelina";
		str1 = str1.toUpperCase();

		int fullstop = 0, digits = 0, vowels = 0, conso = 0, spaces = 0;

		for (int i = 0; i < str1.length(); i++) {
			char ch = str1.charAt(i);

			if (ch >= 'A' && ch <= 'Z') {
				if (ch == 'U' || ch == 'A' || ch == 'E' || ch == 'O' || ch == 'I') {
					vowels++;
				} else {
					conso++;
				}
			} else if (ch >= 0 && ch <= 9) {
				digits++;
			} else if (ch == '.') {
				fullstop++;
			} else if (ch == ' ') {
				spaces++;
			}

		}
		
		System.out.println("Total Vowels : " + vowels);
		System.out.println("Total Consonants : " + conso);
		System.out.println("Total Digits : " + digits);
		System.out.println("Total Spaces : " + spaces);
		System.out.println("Total Fullstops : " + fullstop);
	}

}
