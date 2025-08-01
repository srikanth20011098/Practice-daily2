package ChatGPT_Questions_Package;

public class LongestwordinSentence {
	public static void main(String[] args) {

		String str = "My Name is Billa, B for BIlla, Okate Vachanilla Sainyam la ";
		String[] words = str.split(" ");

		String longest =" ";

		for (int i = 0; i < words.length; i++) {
			if(words[i].length() > longest.length()) {
				longest = words[i];
				
			}

		}
		
		System.out.println("Longest word is  : " + longest);

	}

}
