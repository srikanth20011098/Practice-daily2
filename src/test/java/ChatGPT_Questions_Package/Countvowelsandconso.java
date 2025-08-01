package ChatGPT_Questions_Package;

public class Countvowelsandconso {

	public static void main(String[] args) {

		String str = "Chalti hai kya 9 se 12";
		str = str.toUpperCase();

		int digits = 0, vowels = 0, conso = 0, space = 0;

		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);
			if (ch >= 'A' && ch <= 'Z') {
				if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' ) {
					vowels++;
				}
				else {
					conso++;
				}

			}
			else if (ch >= '0' && ch <= '9') {
				digits++;
			}
			else if (ch == ' ') {
				space++;
			}
			
			
		}
		System.out.println( " Vowel = " + vowels);
		System.out.println( " digits = " + digits);
		System.out.println( " conso = " + conso);
		System.out.println( " space = " + space);
	}

}
