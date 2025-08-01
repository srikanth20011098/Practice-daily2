package Srikanth_Stringspackage;

public class String_removeSpaces {
	public static void main(String[] args) {

		String str1 = "Jabilli Nuvve Cheppamma";
		String wthspc = "";

		for (int i = 0; i < str1.length(); i++) {
			if(str1.charAt(i) != ' ') {
				
				wthspc += str1.charAt(i) ;
				
			}

		}
		System.out.println(wthspc);
	}

}
