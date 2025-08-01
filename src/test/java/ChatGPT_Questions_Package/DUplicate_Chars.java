package ChatGPT_Questions_Package;

public class DUplicate_Chars {
	public static void main(String[] args) {

		String str = "Vairal_Vayyari";
		str = str.toUpperCase();

		char[] chars = str.toCharArray();

		for (int i = 0; i < chars.length; i++) {
			int count = 1;

			if (chars[i] == '*') {
				continue;
			}
			for (int j = i + 1; j < chars.length; j++) {
				if (chars[i] == chars[j] && chars[i] != '*') {
					count++;
					chars[j] = '*';
				}
			}
			
				System.out.println(chars[i] + " - " + count);
			
		}

	}

}
