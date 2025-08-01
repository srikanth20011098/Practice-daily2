package Srikanth_Stringspackage;

public class String_reverse {
	public static void main(String[] args) {

		String str = "Khamzat Chimaev";
		String rev = "";

		str = str.toUpperCase();

		for (int i = str.length() - 1; i >= 0; i--) {
			rev += str.charAt(i);
		}
		System.out.println(rev);

		if (rev.equals(str)) {
			System.out.println("Yes palindrome.");
		} else {
			System.out.println("NOT a Palindrome.");
		}
	}

}
